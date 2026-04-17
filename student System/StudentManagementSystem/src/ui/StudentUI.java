package ui;

import dao.DBConnection;
import exception.StudentException;
import model.Student;
import service.StudentService;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.logging.Logger;

public class StudentUI extends JFrame {
    private static final Logger LOG = Logger.getLogger(StudentUI.class.getName());

    private static final Color CLR_BG     = new Color(245, 247, 250);
    private static final Color CLR_HEADER = new Color(30,  30,  47);
    private static final Color CLR_ADD    = new Color(46,  139, 87);
    private static final Color CLR_UPDATE = new Color(218, 165, 32);
    private static final Color CLR_DELETE = new Color(178, 34,  34);
    private static final Color CLR_SEARCH = new Color(70,  130, 180);
    private static final Color CLR_EXPORT = new Color(100, 100, 200);
    private static final Color CLR_CLEAR  = new Color(120, 120, 120);

    private static final int PAGE_SIZE = 10;
    private int currentPage = 1;
    private int totalPages  = 1;

    private JTextField txtId, txtName, txtDept, txtEmail, txtSearch;
    private JTable            table;
    private DefaultTableModel tableModel;
    private JLabel            lblStatus, lblPage;
    private JButton           btnPrev, btnNext;

    private final StudentService service = new StudentService();
    private List<Student> currentData;

    public StudentUI() {
        setTitle("Student Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1050, 680);
        setMinimumSize(new Dimension(900, 580));
        setLocationRelativeTo(null);
        getContentPane().setBackground(CLR_BG);
        setLayout(new BorderLayout());

        add(buildHeader(),    BorderLayout.NORTH);
        add(buildMainPanel(), BorderLayout.CENTER);
        add(buildStatusBar(), BorderLayout.SOUTH);

        addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent e) { DBConnection.closeConnection(); }
        });

        refreshTable();
        setVisible(true);
    }

    private JPanel buildHeader() {
        JPanel h = new JPanel(new BorderLayout());
        h.setBackground(CLR_HEADER);
        h.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));
        JLabel title = new JLabel("Student Management System");
        title.setFont(new Font("SansSerif", Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        JLabel sub = new JLabel("Admin Panel");
        sub.setFont(new Font("SansSerif", Font.PLAIN, 12));
        sub.setForeground(new Color(180, 180, 200));
        JPanel left = new JPanel(new GridLayout(2, 1));
        left.setOpaque(false);
        left.add(title); left.add(sub);
        h.add(left, BorderLayout.WEST);
        return h;
    }

    private JSplitPane buildMainPanel() {
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, buildFormPanel(), buildTablePanel());
        split.setDividerLocation(310);
        split.setDividerSize(4);
        split.setBorder(null);
        return split;
    }

    private JPanel buildFormPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 12));

        txtId    = field("e.g. 1001");
        txtName  = field("Full name");
        txtDept  = field("e.g. Computer Science");
        txtEmail = field("user@example.com");

        JPanel fields = new JPanel(new GridLayout(8, 1, 0, 4));
        fields.setOpaque(false);
        fields.add(lbl("Student ID *")); fields.add(txtId);
        fields.add(lbl("Name *"));       fields.add(txtName);
        fields.add(lbl("Department *")); fields.add(txtDept);
        fields.add(lbl("Email *"));      fields.add(txtEmail);

        JButton btnAdd    = btn("Add Student", CLR_ADD);
        JButton btnUpdate = btn("Update",      CLR_UPDATE);
        JButton btnDelete = btn("Delete",      CLR_DELETE);
        JButton btnClear  = btn("Clear Form",  CLR_CLEAR);
        JButton btnExport = btn("Export CSV",  CLR_EXPORT);

        JPanel btns = new JPanel(new GridLayout(5, 1, 0, 6));
        btns.setOpaque(false);
        btns.add(btnAdd); btns.add(btnUpdate); btns.add(btnDelete); btns.add(btnClear); btns.add(btnExport);

        JLabel sec = new JLabel("Student Details");
        sec.setFont(new Font("SansSerif", Font.BOLD, 14));
        sec.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));

        panel.add(sec,    BorderLayout.NORTH);
        panel.add(fields, BorderLayout.CENTER);
        panel.add(btns,   BorderLayout.SOUTH);

        btnAdd.addActionListener(e    -> handleAdd());
        btnUpdate.addActionListener(e -> handleUpdate());
        btnDelete.addActionListener(e -> handleDelete());
        btnClear.addActionListener(e  -> clearForm());
        btnExport.addActionListener(e -> handleExport());
        return panel;
    }

    private JPanel buildTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 8));
        panel.setBackground(CLR_BG);
        panel.setBorder(BorderFactory.createEmptyBorder(16, 8, 8, 16));

        txtSearch = field("Search by ID or Name...");
        JButton btnSearch  = btn("Search",  CLR_SEARCH);
        JButton btnRefresh = btn("Refresh", CLR_CLEAR);

        JPanel searchBar = new JPanel(new BorderLayout(6, 0));
        searchBar.setOpaque(false);
        searchBar.add(txtSearch, BorderLayout.CENTER);
        JPanel sBtns = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        sBtns.setOpaque(false);
        sBtns.add(btnSearch); sBtns.add(btnRefresh);
        searchBar.add(sBtns, BorderLayout.EAST);

        String[] cols = {"ID", "Name", "Department", "Email"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
            @Override public Class<?> getColumnClass(int c) { return c == 0 ? Integer.class : String.class; }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(26);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        table.getTableHeader().setBackground(CLR_HEADER);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setPreferredSize(new Dimension(0, 32));
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.setBackground(Color.WHITE);
        table.setSelectionBackground(new Color(200, 220, 255));

        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object val, boolean sel, boolean foc, int row, int col) {
                Component c = super.getTableCellRendererComponent(t, val, sel, foc, row, col);
                if (!sel) c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(245, 248, 255));
                return c;
            }
        });

        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(tableModel);
        table.setRowSorter(sorter);

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) populateFromTable();
        });

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 230)));

        btnPrev = new JButton("Prev");
        btnNext = new JButton("Next");
        lblPage = new JLabel("Page 1 of 1", SwingConstants.CENTER);
        lblPage.setFont(new Font("SansSerif", Font.BOLD, 12));
        btnPrev.addActionListener(e -> { if (currentPage > 1)           { currentPage--; refreshTable(); } });
        btnNext.addActionListener(e -> { if (currentPage < totalPages)  { currentPage++; refreshTable(); } });

        JPanel pageBar = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 4));
        pageBar.setOpaque(false);
        pageBar.add(btnPrev); pageBar.add(lblPage); pageBar.add(btnNext);

        panel.add(searchBar, BorderLayout.NORTH);
        panel.add(scroll,    BorderLayout.CENTER);
        panel.add(pageBar,   BorderLayout.SOUTH);

        btnSearch.addActionListener(e  -> handleSearch());
        btnRefresh.addActionListener(e -> { txtSearch.setText(""); currentPage = 1; refreshTable(); });
        txtSearch.addActionListener(e  -> handleSearch());
        return panel;
    }

    private JPanel buildStatusBar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(CLR_HEADER);
        bar.setBorder(BorderFactory.createEmptyBorder(4, 16, 4, 16));
        lblStatus = new JLabel("Ready");
        lblStatus.setForeground(new Color(180, 220, 180));
        lblStatus.setFont(new Font("SansSerif", Font.PLAIN, 12));
        bar.add(lblStatus, BorderLayout.WEST);
        return bar;
    }

    private void handleAdd() {
        Student s = fromForm(); if (s == null) return;
        try { service.addStudent(s); status("Student ID " + s.getId() + " added.", true); clearForm(); currentPage = 1; refreshTable(); }
        catch (StudentException ex) { err(ex.getMessage()); }
    }

    private void handleUpdate() {
        Student s = fromForm(); if (s == null) return;
        if (confirm("Update student ID " + s.getId() + "?") != JOptionPane.YES_OPTION) return;
        try { service.updateStudent(s); status("Student ID " + s.getId() + " updated.", true); clearForm(); refreshTable(); }
        catch (StudentException ex) { err(ex.getMessage()); }
    }

    private void handleDelete() {
        String idTxt = txtId.getText().trim();
        if (idTxt.isEmpty()) { err("Select a student or enter an ID."); return; }
        int id;
        try { id = Integer.parseInt(idTxt); } catch (NumberFormatException e) { err("ID must be an integer."); return; }
        if (confirm("Permanently delete student ID " + id + "?") != JOptionPane.YES_OPTION) return;
        try { service.deleteStudent(id); status("Student ID " + id + " deleted.", true); clearForm(); refreshTable(); }
        catch (StudentException ex) { err(ex.getMessage()); }
    }

    private void handleSearch() {
        String q = txtSearch.getText().trim(); currentPage = 1;
        try {
            List<Student> res = service.search(q);
            loadTable(res);
            btnPrev.setEnabled(false); btnNext.setEnabled(false);
            lblPage.setText(res.size() + " result(s)");
            status("Found " + res.size() + " result(s).", true);
        } catch (StudentException ex) { err(ex.getMessage()); }
    }

    private void handleExport() {
        if (currentData == null || currentData.isEmpty()) { err("No data to export."); return; }
        CsvExporter.export(getRootPane(), currentData);
    }

    private void refreshTable() {
        try {
            int total = service.getTotalCount();
            totalPages = Math.max(1, (int) Math.ceil((double) total / PAGE_SIZE));
            if (currentPage > totalPages) currentPage = totalPages;
            currentData = service.getStudentsPaged(currentPage, PAGE_SIZE);
            loadTable(currentData);
            lblPage.setText("Page " + currentPage + " of " + totalPages);
            btnPrev.setEnabled(currentPage > 1);
            btnNext.setEnabled(currentPage < totalPages);
            status("Page " + currentPage + "/" + totalPages + "  |  Total: " + total, true);
        } catch (StudentException ex) { err(ex.getMessage()); }
    }

    private void loadTable(List<Student> list) {
        tableModel.setRowCount(0);
        for (Student s : list)
            tableModel.addRow(new Object[]{s.getId(), s.getName(), s.getDepartment(), s.getEmail()});
    }

    private void populateFromTable() {
        int row = table.getSelectedRow(); if (row < 0) return;
        int mr = table.convertRowIndexToModel(row);
        txtId.setText(tableModel.getValueAt(mr, 0).toString());
        txtName.setText(tableModel.getValueAt(mr, 1).toString());
        txtDept.setText(tableModel.getValueAt(mr, 2).toString());
        txtEmail.setText(tableModel.getValueAt(mr, 3).toString());
    }

    private Student fromForm() {
        String idTxt = txtId.getText().trim(), name = txtName.getText().trim(),
               dept  = txtDept.getText().trim(), email = txtEmail.getText().trim();
        if (idTxt.isEmpty() || name.isEmpty() || dept.isEmpty() || email.isEmpty()) { err("All fields are required."); return null; }
        int id;
        try { id = Integer.parseInt(idTxt); } catch (NumberFormatException e) { err("ID must be an integer."); return null; }
        return new Student(id, name, dept, email);
    }

    private void clearForm() {
        txtId.setText(""); txtName.setText(""); txtDept.setText(""); txtEmail.setText("");
        table.clearSelection();
    }

    private JTextField field(String tip) {
        JTextField f = new JTextField();
        f.setFont(new Font("SansSerif", Font.PLAIN, 13));
        f.setToolTipText(tip);
        f.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 210)),
            BorderFactory.createEmptyBorder(4, 6, 4, 6)));
        return f;
    }

    private JLabel lbl(String text) {
        JLabel l = new JLabel(text); l.setFont(new Font("SansSerif", Font.BOLD, 12)); return l;
    }

    private JButton btn(String text, Color bg) {
        JButton b = new JButton(text);
        b.setBackground(bg); b.setForeground(Color.WHITE); b.setFocusPainted(false);
        b.setFont(new Font("SansSerif", Font.BOLD, 12));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setBorder(BorderFactory.createEmptyBorder(7, 14, 7, 14));
        return b;
    }

    private void status(String msg, boolean ok) {
        lblStatus.setForeground(ok ? new Color(180, 220, 180) : new Color(255, 120, 120));
        lblStatus.setText(msg);
    }

    private void err(String msg) { status(msg, false); JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE); }
    private int  confirm(String msg) { return JOptionPane.showConfirmDialog(this, msg, "Confirm", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE); }
}
