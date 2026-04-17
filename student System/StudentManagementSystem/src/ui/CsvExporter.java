package ui;

import model.Student;
import javax.swing.*;
import java.io.*;
import java.util.List;
import java.util.logging.Logger;

public class CsvExporter {
    private static final Logger LOG = Logger.getLogger(CsvExporter.class.getName());

    public static void export(JComponent parent, List<Student> students) {
        JFileChooser fc = new JFileChooser();
        fc.setDialogTitle("Export to CSV");
        fc.setSelectedFile(new java.io.File("students.csv"));
        if (fc.showSaveDialog(parent) != JFileChooser.APPROVE_OPTION) return;

        java.io.File file = fc.getSelectedFile();
        if (!file.getName().toLowerCase().endsWith(".csv"))
            file = new java.io.File(file.getAbsolutePath() + ".csv");

        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            pw.println("ID,Name,Department,Email");
            for (Student s : students)
                pw.printf("%d,%s,%s,%s%n", s.getId(), csv(s.getName()), csv(s.getDepartment()), csv(s.getEmail()));
            JOptionPane.showMessageDialog(parent, "Exported " + students.size() + " records to:\n" + file.getAbsolutePath(),
                    "Export Successful", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            LOG.severe("CSV export failed: " + e.getMessage());
            JOptionPane.showMessageDialog(parent, "Export failed: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static String csv(String v) {
        if (v == null) return "";
        return (v.contains(",") || v.contains("\"") || v.contains("\n"))
            ? "\"" + v.replace("\"", "\"\"") + "\"" : v;
    }
}
