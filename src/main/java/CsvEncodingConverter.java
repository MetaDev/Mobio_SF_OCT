import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.*;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.List;

public class CsvEncodingConverter {

    private static final Charset SOURCE = Charset.forName("windows-1252");
    private static final Charset TARGET = StandardCharsets.UTF_8;

    private static final Set<String> COLUMNS_TO_REMOVE = new HashSet<String>(Arrays.asList(
            "Shipping and Handling Currency",
            "Grand Total incl S/H and VAT Currency",
            "Total BTW - TVA at 6% Currency",
            "6% BTW - TVA Total Currency",
            "Total BTW - TVA at 21% Currency",
            "21% BTW - TVA Total Currency"
    ));

    private static final Set<String> SHIPPING_VAT_CODE_COLUMNS = new HashSet<String>(Arrays.asList(
            "Shipping and Handling VAT Code",
            "Shipping and Handling BTW - TVA %"
    ));

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                createAndShowUI();
            }
        });
    }

    private static void createAndShowUI() {
        JFrame frame = new JFrame("CSV Pre-Formatter - Keep Amounts");
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setSize(760, 280);
        frame.setLocationRelativeTo(null);

        JLabel info = new JLabel(
                "<html>This converts a CSV exported in <b>Windows-1252</b> to <b>UTF-8</b> for middleware imports.<br>" +
                        "It removes redundant currency columns, normalizes shipping VAT code values, supports multiline quoted CSV fields,<br>" +
                        "and <b>keeps all amount values unchanged</b>.</html>"
        );
        info.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton convertBtn = new JButton("Select CSV and Convert…");
        convertBtn.setPreferredSize(new Dimension(260, 42));
        convertBtn.addActionListener(e -> runConversion(frame));

        JPanel center = new JPanel();
        center.add(convertBtn);

        frame.getContentPane().setLayout(new BorderLayout());
        frame.getContentPane().add(info, BorderLayout.NORTH);
        frame.getContentPane().add(center, BorderLayout.CENTER);

        frame.setVisible(true);
    }

    private static void runConversion(Component parent) {
        JFileChooser openChooser = new JFileChooser();
        openChooser.setDialogTitle("Select input CSV (Windows-1252)");
        openChooser.setFileFilter(new FileNameExtensionFilter("CSV files", "csv"));

        int openRes = openChooser.showOpenDialog(parent);
        if (openRes != JFileChooser.APPROVE_OPTION) return;

        File inFile = openChooser.getSelectedFile();

        JFileChooser saveChooser = new JFileChooser();
        saveChooser.setDialogTitle("Save output CSV (UTF-8)");
        String defaultName = stripExtension(inFile.getName()) + "_utf8_keep_amounts.csv";
        saveChooser.setSelectedFile(new File(inFile.getParentFile(), defaultName));
        saveChooser.setFileFilter(new FileNameExtensionFilter("CSV files", "csv"));

        int saveRes = saveChooser.showSaveDialog(parent);
        if (saveRes != JFileChooser.APPROVE_OPTION) return;

        File outFile = saveChooser.getSelectedFile();

        try {
            ConversionResult result = convertFile(inFile, outFile);

            String message = "Converted successfully:\n" +
                    inFile.getAbsolutePath() + "\n→\n" +
                    outFile.getAbsolutePath() +
                    "\n\nRemoved columns: " + (result.removedColumns.isEmpty() ? "none" : result.removedColumns) +
                    "\nNormalized shipping VAT code cells: " + result.normalizedVatCodeCount +
                    "\nRows written: " + result.rowCount;

            JOptionPane.showMessageDialog(parent, message, "Done", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    parent,
                    "Conversion failed:\n" + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private static ConversionResult convertFile(File inFile, File outFile) throws IOException {
        try (Reader reader = new BufferedReader(new InputStreamReader(new FileInputStream(inFile), SOURCE));
             Writer writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(outFile), TARGET))) {

            PushbackReader pushbackReader = new PushbackReader(reader, 8192);
            char delimiter = detectDelimiter(pushbackReader);

            List<String> header = readCsvRecord(pushbackReader, delimiter);
            if (header == null || header.isEmpty()) {
                throw new IOException("Input file is empty or unreadable.");
            }

            List<Integer> keepIndexes = new ArrayList<Integer>();
            List<String> removedColumns = new ArrayList<String>();
            int shippingVatCodeIndex = -1;

            for (int i = 0; i < header.size(); i++) {
                String colName = header.get(i).trim();

                if (COLUMNS_TO_REMOVE.contains(colName)) {
                    removedColumns.add(colName);
                } else {
                    keepIndexes.add(i);
                    if (SHIPPING_VAT_CODE_COLUMNS.contains(colName)) {
                        shippingVatCodeIndex = i;
                    }
                }
            }

            int normalizedVatCodeCount = 0;
            int rowCount = 0;

            writeCsvRecord(writer, filterRow(header, keepIndexes), delimiter);

            List<String> row;
            while ((row = readCsvRecord(pushbackReader, delimiter)) != null) {

                if (shippingVatCodeIndex >= 0 && shippingVatCodeIndex < row.size()) {
                    String original = row.get(shippingVatCodeIndex);
                    String normalized = normalizeVatCode(original);

                    if (!safeEquals(original, normalized)) {
                        row.set(shippingVatCodeIndex, normalized);
                        normalizedVatCodeCount++;
                    }
                }

                writeCsvRecord(writer, filterRow(row, keepIndexes), delimiter);
                rowCount++;
            }

            writer.flush();
            return new ConversionResult(removedColumns, normalizedVatCodeCount, rowCount);
        }
    }

    private static List<String> filterRow(List<String> row, List<Integer> keepIndexes) {
        List<String> filtered = new ArrayList<String>(keepIndexes.size());
        for (Integer index : keepIndexes) {
            filtered.add(index < row.size() ? row.get(index) : "");
        }
        return filtered;
    }

    private static String normalizeVatCode(String raw) {
        if (raw == null) return "";

        String value = raw.trim();
        if (value.isEmpty()) return "";

        value = value.replace(',', '.');

        try {
            double d = Double.parseDouble(value);
            int rounded = (int) Math.round(d);
            return String.valueOf(rounded);
        } catch (NumberFormatException ex) {
            return raw;
        }
    }

    private static char detectDelimiter(PushbackReader reader) throws IOException {
        StringBuilder sample = new StringBuilder();
        boolean inQuotes = false;
        int ch;
        int readCount = 0;

        while ((ch = reader.read()) != -1 && readCount < 8192) {
            sample.append((char) ch);
            readCount++;

            if (ch == '"') {
                inQuotes = !inQuotes;
            } else if ((ch == '\n' || ch == '\r') && !inQuotes) {
                break;
            }
        }

        for (int i = sample.length() - 1; i >= 0; i--) {
            reader.unread(sample.charAt(i));
        }

        int semicolons = 0;
        int commas = 0;
        inQuotes = false;

        for (int i = 0; i < sample.length(); i++) {
            char c = sample.charAt(i);
            if (c == '"') {
                if (inQuotes && i + 1 < sample.length() && sample.charAt(i + 1) == '"') {
                    i++;
                } else {
                    inQuotes = !inQuotes;
                }
            } else if (!inQuotes) {
                if (c == ';') semicolons++;
                if (c == ',') commas++;
            }
        }

        return semicolons >= commas ? ';' : ',';
    }

    private static List<String> readCsvRecord(PushbackReader reader, char delimiter) throws IOException {
        List<String> fields = new ArrayList<String>();
        StringBuilder field = new StringBuilder();
        boolean inQuotes = false;
        boolean sawAnyChar = false;

        int ch;
        while ((ch = reader.read()) != -1) {
            sawAnyChar = true;
            char c = (char) ch;

            if (c == '"') {
                if (inQuotes) {
                    int next = reader.read();
                    if (next == '"') {
                        field.append('"');
                    } else {
                        inQuotes = false;
                        if (next != -1) {
                            reader.unread(next);
                        }
                    }
                } else {
                    inQuotes = true;
                }
            } else if (c == delimiter && !inQuotes) {
                fields.add(field.toString());
                field.setLength(0);
            } else if ((c == '\n' || c == '\r') && !inQuotes) {
                if (c == '\r') {
                    int next = reader.read();
                    if (next != '\n' && next != -1) {
                        reader.unread(next);
                    }
                }
                fields.add(field.toString());
                return fields;
            } else {
                field.append(c);
            }
        }

        if (!sawAnyChar) {
            return null;
        }

        fields.add(field.toString());
        return fields;
    }

    private static void writeCsvRecord(Writer writer, List<String> fields, char delimiter) throws IOException {
        for (int i = 0; i < fields.size(); i++) {
            if (i > 0) {
                writer.write(delimiter);
            }

            String field = fields.get(i);
            if (field == null) {
                field = "";
            }

            boolean mustQuote =
                    field.indexOf(delimiter) >= 0 ||
                            field.indexOf('"') >= 0 ||
                            field.indexOf('\n') >= 0 ||
                            field.indexOf('\r') >= 0;

            if (mustQuote) {
                writer.write('"');
                for (int j = 0; j < field.length(); j++) {
                    char c = field.charAt(j);
                    if (c == '"') {
                        writer.write("\"\"");
                    } else {
                        writer.write(c);
                    }
                }
                writer.write('"');
            } else {
                writer.write(field);
            }
        }
        writer.write(System.lineSeparator());
    }

    private static boolean safeEquals(String a, String b) {
        return a == null ? b == null : a.equals(b);
    }

    private static String stripExtension(String name) {
        int dot = name.lastIndexOf('.');
        return (dot > 0) ? name.substring(0, dot) : name;
    }

    private static class ConversionResult {
        private final List<String> removedColumns;
        private final int normalizedVatCodeCount;
        private final int rowCount;

        private ConversionResult(List<String> removedColumns, int normalizedVatCodeCount, int rowCount) {
            this.removedColumns = removedColumns;
            this.normalizedVatCodeCount = normalizedVatCodeCount;
            this.rowCount = rowCount;
        }
    }
}