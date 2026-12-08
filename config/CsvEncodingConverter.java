{\rtf1\ansi\ansicpg1252\cocoartf2822
\cocoatextscaling0\cocoaplatform0{\fonttbl\f0\fswiss\fcharset0 Helvetica;}
{\colortbl;\red255\green255\blue255;}
{\*\expandedcolortbl;;}
\paperw11900\paperh16840\margl1440\margr1440\vieww33400\viewh17900\viewkind0
\pard\tx720\tx1440\tx2160\tx2880\tx3600\tx4320\tx5040\tx5760\tx6480\tx7200\tx7920\tx8640\pardirnatural\partightenfactor0

\f0\fs24 \cf0 import javax.swing.*;\
import javax.swing.filechooser.FileNameExtensionFilter;\
import java.awt.*;\
import java.io.*;\
import java.nio.charset.Charset;\
import java.nio.charset.StandardCharsets;\
\
public class CsvEncodingConverter \{\
\
    private static final Charset SOURCE = Charset.forName("windows-1252");\
    private static final Charset TARGET = StandardCharsets.UTF_8;\
\
    public static void main(String[] args) \{\
        SwingUtilities.invokeLater(CsvEncodingConverter::createAndShowUI);\
    \}\
\
    private static void createAndShowUI() \{\
        JFrame frame = new JFrame("CSV Encoding Converter (Windows-1252 \uc0\u8594  UTF-8)");\
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);\
        frame.setSize(520, 220);\
        frame.setLocationRelativeTo(null);\
\
        JLabel info = new JLabel("<html>This converts a CSV exported in <b>Windows-1252</b> to <b>UTF-8</b> " +\
                "for middleware imports.<br>It does not change delimiters or content, only encoding.</html>");\
        info.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));\
\
        JButton convertBtn = new JButton("Select CSV and Convert\'85");\
        convertBtn.setPreferredSize(new Dimension(240, 40));\
        convertBtn.addActionListener(e -> runConversion(frame));\
\
        JPanel center = new JPanel();\
        center.add(convertBtn);\
\
        frame.getContentPane().setLayout(new BorderLayout());\
        frame.getContentPane().add(info, BorderLayout.NORTH);\
        frame.getContentPane().add(center, BorderLayout.CENTER);\
\
        frame.setVisible(true);\
    \}\
\
    private static void runConversion(Component parent) \{\
        JFileChooser openChooser = new JFileChooser();\
        openChooser.setDialogTitle("Select input CSV (Windows-1252)");\
        openChooser.setFileFilter(new FileNameExtensionFilter("CSV files", "csv"));\
\
        int openRes = openChooser.showOpenDialog(parent);\
        if (openRes != JFileChooser.APPROVE_OPTION) return;\
\
        File inFile = openChooser.getSelectedFile();\
\
        JFileChooser saveChooser = new JFileChooser();\
        saveChooser.setDialogTitle("Save output CSV (UTF-8)");\
        String defaultName = stripExtension(inFile.getName()) + "_utf8.csv";\
        saveChooser.setSelectedFile(new File(inFile.getParentFile(), defaultName));\
        saveChooser.setFileFilter(new FileNameExtensionFilter("CSV files", "csv"));\
\
        int saveRes = saveChooser.showSaveDialog(parent);\
        if (saveRes != JFileChooser.APPROVE_OPTION) return;\
\
        File outFile = saveChooser.getSelectedFile();\
\
        try \{\
            convertFile(inFile, outFile);\
            JOptionPane.showMessageDialog(parent,\
                    "Converted successfully:\\n" + inFile.getAbsolutePath() + "\\n\uc0\u8594 \\n" + outFile.getAbsolutePath(),\
                    "Done",\
                    JOptionPane.INFORMATION_MESSAGE);\
        \} catch (Exception ex) \{\
            JOptionPane.showMessageDialog(parent,\
                    "Conversion failed:\\n" + ex.getMessage(),\
                    "Error",\
                    JOptionPane.ERROR_MESSAGE);\
        \}\
    \}\
\
    private static void convertFile(File inFile, File outFile) throws IOException \{\
        // Stream conversion line-by-line to handle large files without loading into memory.\
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(inFile), SOURCE));\
             BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(outFile), TARGET))) \{\
\
            char[] buf = new char[8192];\
            int read;\
            while ((read = reader.read(buf)) != -1) \{\
                writer.write(buf, 0, read);\
            \}\
        \}\
    \}\
\
    private static String stripExtension(String name) \{\
        int dot = name.lastIndexOf('.');\
        return (dot > 0) ? name.substring(0, dot) : name;\
    \}\
\}\
}