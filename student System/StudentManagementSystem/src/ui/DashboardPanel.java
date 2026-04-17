package ui;

import exception.StudentException;
import service.StudentService;
import java.util.Map;
import java.awt.*;
import javax.swing.*;

public class DashboardPanel extends JPanel {
    private final StudentService service;
    private Map<String, Integer> deptStats;
    private int total;

    public DashboardPanel(StudentService service) {
        this.service = service;
        setBackground(new Color(245, 247, 250));
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        refresh();
    }

    public void refresh() {
        try {
            total     = service.getTotalCount();
            deptStats = service.getAllStudents().stream()
                .collect(java.util.stream.Collectors.groupingBy(
                    s -> s.getDepartment(),
                    java.util.LinkedHashMap::new,
                    java.util.stream.Collectors.summingInt(s -> 1)));
        } catch (StudentException e) {
            deptStats = new java.util.LinkedHashMap<>();
        }
        removeAll();
        JPanel cards = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        cards.setOpaque(false);
        cards.add(card("Total Students",  String.valueOf(total),           new Color(46, 139, 87)));
        cards.add(card("Departments",     String.valueOf(deptStats.size()), new Color(70, 130, 180)));
        add(cards,          BorderLayout.NORTH);
        add(new BarChart(deptStats), BorderLayout.CENTER);
        revalidate(); repaint();
    }

    private JPanel card(String label, String value, Color color) {
        JPanel c = new JPanel(new GridLayout(2, 1, 0, 4));
        c.setBackground(color);
        c.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));
        c.setPreferredSize(new Dimension(160, 70));
        JLabel v = new JLabel(value, SwingConstants.CENTER);
        v.setFont(new Font("SansSerif", Font.BOLD, 28));
        v.setForeground(Color.WHITE);
        JLabel l = new JLabel(label, SwingConstants.CENTER);
        l.setFont(new Font("SansSerif", Font.PLAIN, 12));
        l.setForeground(new Color(220, 240, 220));
        c.add(v); c.add(l);
        return c;
    }

    private static class BarChart extends JPanel {
        private final Map<String, Integer> data;
        private static final Color[] COLORS = {
            new Color(70, 130, 180), new Color(46, 139, 87),
            new Color(218, 165, 32), new Color(178, 34, 34),
            new Color(138, 43, 226), new Color(0, 139, 139)
        };

        BarChart(Map<String, Integer> data) {
            this.data = data;
            setBackground(Color.WHITE);
            setBorder(BorderFactory.createLineBorder(new Color(220, 220, 230)));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (data == null || data.isEmpty()) {
                g.setFont(new Font("SansSerif", Font.ITALIC, 13));
                g.setColor(Color.GRAY);
                g.drawString("No data to display.", 20, 40);
                return;
            }
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int max = data.values().stream().max(Integer::compare).orElse(1);
            int pl = 50, pb = 40, pt = 20, pr = 20;
            int cw = getWidth() - pl - pr, ch = getHeight() - pb - pt;
            int n = data.size(), bw = Math.max(20, cw / (n * 2 + 1)), gap = bw;
            int x = pl + gap, ci = 0;
            for (Map.Entry<String, Integer> e : data.entrySet()) {
                int bh = (int) ((double) e.getValue() / max * ch);
                int y = pt + ch - bh;
                g2.setColor(COLORS[ci % COLORS.length]);
                g2.fillRoundRect(x, y, bw, bh, 6, 6);
                g2.setColor(Color.DARK_GRAY);
                g2.setFont(new Font("SansSerif", Font.BOLD, 11));
                g2.drawString(String.valueOf(e.getValue()), x + bw / 4, y - 4);
                g2.setFont(new Font("SansSerif", Font.PLAIN, 10));
                String d = e.getKey().length() > 10 ? e.getKey().substring(0, 9) + "…" : e.getKey();
                g2.drawString(d, x, pt + ch + 14);
                x += bw + gap; ci++;
            }
            g2.setColor(new Color(180, 180, 190));
            g2.drawLine(pl, pt, pl, pt + ch);
            g2.drawLine(pl, pt + ch, getWidth() - pr, pt + ch);
            g2.setFont(new Font("SansSerif", Font.BOLD, 13));
            g2.setColor(new Color(60, 60, 80));
            g2.drawString("Students per Department", pl, pt - 4);
        }
    }
}
