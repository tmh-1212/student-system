package ui;

import javax.swing.*;
import java.awt.*;

public class LoginDialog extends JDialog {
    private static final String VALID_USER = System.getenv("ADMIN_USER")     != null ? System.getenv("ADMIN_USER")     : "admin";
    private static final String VALID_PASS = System.getenv("ADMIN_PASSWORD") != null ? System.getenv("ADMIN_PASSWORD") : "admin123";

    private JTextField     txtUser;
    private JPasswordField txtPass;
    private boolean        authenticated = false;

    public LoginDialog(Frame parent) {
        super(parent, "Admin Login", true);
        setSize(360, 220);
        setLocationRelativeTo(parent);
        setResizable(false);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        buildUI();
    }

    private void buildUI() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(new Color(30, 30, 47));

        JLabel header = new JLabel("Student Management System", SwingConstants.CENTER);
        header.setFont(new Font("SansSerif", Font.BOLD, 14));
        header.setForeground(Color.WHITE);
        header.setBorder(BorderFactory.createEmptyBorder(14, 0, 10, 0));
        root.add(header, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(2, 2, 8, 10));
        form.setBackground(new Color(30, 30, 47));
        form.setBorder(BorderFactory.createEmptyBorder(0, 30, 10, 30));
        txtUser = new JTextField();
        txtPass = new JPasswordField();
        form.add(lbl("Username:")); form.add(txtUser);
        form.add(lbl("Password:")); form.add(txtPass);
        root.add(form, BorderLayout.CENTER);

        JButton btnLogin  = btn("Login",  new Color(67, 160, 71));
        JButton btnCancel = btn("Cancel", new Color(100, 100, 120));
        JPanel btns = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        btns.setBackground(new Color(30, 30, 47));
        btns.add(btnLogin); btns.add(btnCancel);
        root.add(btns, BorderLayout.SOUTH);

        setContentPane(root);
        btnLogin.addActionListener(e  -> attemptLogin());
        btnCancel.addActionListener(e -> dispose());
        txtPass.addActionListener(e   -> attemptLogin());
    }

    private void attemptLogin() {
        String user = txtUser.getText().trim();
        String pass = new String(txtPass.getPassword());
        if (VALID_USER.equals(user) && VALID_PASS.equals(pass)) {
            authenticated = true;
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid username or password.", "Login Failed", JOptionPane.ERROR_MESSAGE);
            txtPass.setText(""); txtPass.requestFocus();
        }
    }

    public boolean isAuthenticated() { return authenticated; }

    private JLabel lbl(String t) {
        JLabel l = new JLabel(t); l.setForeground(Color.LIGHT_GRAY);
        l.setFont(new Font("SansSerif", Font.PLAIN, 13)); return l;
    }
    private JButton btn(String t, Color bg) {
        JButton b = new JButton(t); b.setBackground(bg);
        b.setForeground(Color.WHITE); b.setFocusPainted(false); return b;
    }
}
