package ui;

import model.Student;
import javax.swing.*;
import java.awt.*;
import java.awt.print.*;
import java.util.List;
import java.util.logging.Logger;

public class PdfExporter implements Printable {
    private static final Logger LOG = Logger.getLogger(PdfExporter.class.getName());
    private final List<Student> students;
    private static final int ROWS_PER_PAGE = 30;
    private static final String[] HDR = {"ID", "Name", "Department", "Email", "Phone", "Age"};
    private static final int[]    COL = { 50,   160,    160,          200,      90,     40};

    public PdfExporter(List<Student> students) { this.students = students; }

    public static void print(JComponent parent, List<Student> students) {
        if (students == null || students.isEmpty()) {
            JOptionPane.showMessageDialog(parent, "No data to print.");
            return;
        }
        PrinterJob job = PrinterJob.getPrinterJob();
        job.setJobName("Student Report");
        PageFormat pf = job.defaultPage();
        pf.setOrientation(PageFormat.LANDSCAPE);
        job.setPrintable(new PdfExporter(students), pf);
        if (job.printDialog()) {
            try {
                job.print();
                JOptionPane.showMessageDialog(parent, "Print job sent.",
                        "Print", JOptionPane.INFORMATION_MESSAGE);
            } catch (PrinterException e) {
                JOptionPane.showMessageDialog(parent, "Print failed: " + e.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    @Override
    public int print(Graphics graphics, PageFormat pf, int pageIndex) {
        int pages = (int) Math.ceil((double) students.size() / ROWS_PER_PAGE);
        if (pageIndex >= pages) return NO_SUCH_PAGE;
        Graphics2D g2 = (Graphics2D) graphics;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.translate(pf.getImageableX(), pf.getImageableY());
        int y = 20, x0 = 0;
        g2.setFont(new Font("SansSerif", Font.BOLD, 14));
        g2.setColor(new Color(30, 30, 47));
        g2.drawString("Student Management System — Report", x0, y); y += 6;
        g2.drawLine(x0, y, (int) pf.getImageableWidth(), y); y += 14;
        g2.setFont(new Font("SansSerif", Font.BOLD, 10));
        int x = x0;
        for (int i = 0; i < HDR.length; i++) { g2.drawString(HDR[i], x + 2, y); x += COL[i]; }
        y += 4;
        g2.setColor(Color.LIGHT_GRAY);
        g2.drawLine(x0, y, (int) pf.getImageableWidth(), y); y += 10;
        int start = pageIndex * ROWS_PER_PAGE;
        int end   = Math.min(start + ROWS_PER_PAGE, students.size());
        g2.setFont(new Font("SansSerif", Font.PLAIN, 9));
        for (int i = start; i < end; i++) {
            Student s = students.get(i);
            if (i % 2 == 0) {
                g2.setColor(new Color(245, 248, 255));
                g2.fillRect(x0, y - 9, (int) pf.getImageableWidth(), 12);
            }
            g2.setColor(Color.DARK_GRAY);
            x = x0;
            String[] cells = { String.valueOf(s.getId()), s.getName(), s.getDepartment(),
                s.getEmail(), s.getPhone(), s.getAge() > 0 ? String.valueOf(s.getAge()) : "" };
            for (int c = 0; c < cells.length; c++) {
                String cell = cells[c].length() > 28 ? cells[c].substring(0, 26) + "…" : cells[c];
                g2.drawString(cell, x + 2, y);
                x += COL[c];
            }
            y += 13;
        }
        g2.setFont(new Font("SansSerif", Font.ITALIC, 9));
        g2.setColor(Color.GRAY);
        g2.drawString("Page " + (pageIndex + 1) + " of " + pages,
                (int)(pf.getImageableWidth() / 2) - 20, (int)pf.getImageableHeight() - 10);
        return PAGE_EXISTS;
    }
}
