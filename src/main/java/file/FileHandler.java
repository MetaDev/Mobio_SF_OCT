package file;

import java.awt.FileDialog;
import java.awt.Frame;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import com.opencsv.CSVParser;
import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import com.opencsv.CSVWriter;
import com.opencsv.CSVWriterBuilder;
import com.opencsv.ICSVWriter;

import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.io.IOException;
import java.util.List;
import com.opencsv.CSVWriter;
import com.opencsv.exceptions.CsvValidationException;
import gui.component.custom.OKNotificationWindow;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;
import util.AppUtil;

public class FileHandler {

    public static String configPath = "./config";

    public static void overwriteFile(String filename, String text) {
        FileOutputStream fos = null;
        try {
            // don't append, but overwrite
            fos = new FileOutputStream(filename, false);
            fos.write(text.getBytes("UTF-8"));
        } catch (IOException e) {
            FileHandler.close(fos);
        }
    }

    public static void appendToFile(String filename, String text) {
        FileOutputStream fos = null;
        try {
            // append
            fos = new FileOutputStream(filename, true);
            fos.write(text.getBytes("UTF-8"));
        } catch (IOException e) {
            FileHandler.close(fos);
        }
    }

    private static InputStream getInputStream(String path) {
        return FileHandler.class.getClassLoader().getResourceAsStream(path);
    }
   
    // private static OutputStream getOutpuStream(String path){
    // return FileHandler.class.getClassLoader()
    // .getResourceAsStream(path);
    // }
    public static List<String[]> parseCSV(String fileName, char seperator,
                                          char quote, int headerLinesSkipped, boolean skipTooShortLines) {

        try {
            InputStreamReader inputReader = new InputStreamReader(
                    new FileInputStream(fileName), "UTF-8");

            CSVParser parser = new CSVParserBuilder()
                    .withSeparator(seperator)
                    .withQuoteChar(quote)
                    .build();

            CSVReader reader = new CSVReaderBuilder(inputReader)
                    .withCSVParser(parser)
                    .withSkipLines(headerLinesSkipped)
                    .build();

            List<String[]> list = new ArrayList<>();
            int nrOfFields = 0;
            String[] nextLine;

            while ((nextLine = reader.readNext()) != null) {
                if (nrOfFields == 0) {
                    nrOfFields = nextLine.length;
                }

                if (!skipTooShortLines || nextLine.length == nrOfFields) {
                    list.add(nextLine);
                }
            }

            reader.close();
            return list;

        } catch (IOException e) {
            e.printStackTrace();
        } catch (CsvValidationException e) {
            throw new RuntimeException(e);
        }

        return null;
    }


    public static List<String[]> parseCSV(String fileName) {
        return parseCSV(fileName, ',', '\"', 1, true);
    }



    public static void writeCSV(String fileName, List<String[]> lines, boolean append) {
        try (Writer stream = new OutputStreamWriter(
                new FileOutputStream(fileName, append), StandardCharsets.UTF_8)) {

            ICSVWriter writer = new CSVWriterBuilder(stream)
                    .withSeparator(CSVWriter.DEFAULT_SEPARATOR)
                    .withQuoteChar(CSVWriter.DEFAULT_QUOTE_CHARACTER)
                    .withEscapeChar(CSVWriter.DEFAULT_ESCAPE_CHARACTER)
                    .withLineEnd(CSVWriter.DEFAULT_LINE_END)
                    .build();

            writer.writeAll(lines);
            writer.close(); // mag weg wegens try-with-resources, maar geen kwaad

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void cacheCSVMapping(List<String[]> csv,
            Map<String, String> map) {
        for (String[] line : csv) {
            if (line.length != 2){
                OKNotificationWindow
                    .openError("The line that has been parsed is not correctly formatted.\n"
                            + "The format is >>> abcs, heje <<< without the arrows.\n"
                            + "Check if the files in the config folder are correctly formatted.",false);
            }
            map.put(line[0], line[1]);
        }
    }

    public static void flushCSVMapping(Map<String, String> map,
            String[] header, String fileName) {
        List<String[]> mapping = new ArrayList<>();
        mapping.add(header);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            mapping.add(new String[]{entry.getKey(), entry.getValue()});

        }
        // overwrite
        writeCSV(fileName, mapping, false);
    }

    private static void close(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException ignored) {
        }
    }

    public static void openFileSaverForText(String text) {
        // save drawing as txt;
        FileDialog fc = new FileDialog(new Frame(), "Save", FileDialog.SAVE);
        fc.setFile("*.txt");
        fc.setVisible(true);
        String fn = fc.getFile();
        String path = fc.getDirectory();
        if (fn != null && fn != "") {
            try {
                FileWriter fw = new FileWriter(path + "/" + fn);
                fw.write(text);
                fw.close();
            } catch (IOException e1) {
                // TODO Auto-generated catch block
                e1.printStackTrace();
            }
        }

    }
}
