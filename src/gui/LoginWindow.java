package gui;

import dao.DataStore;
import models.*;
import utils.UITheme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * LoginWindow – entry point for the application.
 * Handles login + switch to registration forms.
 * UC01, UC02
 */
public class LoginWindow extends JFrame {

    private CardLayout cardLayout;
    private JPanel cardContainer;

    // Login panel fields
    private JTextField loginEmail;
    private JPasswordField loginPassword;

    // Student register fields
    private JTextField regName, regEmail, regStudentId, regDept;
    private JPasswordField regPassword;

    // Faculty register fields
    private JTextField facName, facEmail, facId, facDesig;
    private JPasswordField facPassword;

    public LoginWindow() {
        UITheme.setLookAndFeel();
        setTitle("Society Management System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 620);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(UITheme.BG_DARK);

        cardLayout = new CardLayout();
        cardContainer = new JPanel(cardLayout);
        cardContainer.setBackground(UITheme.BG_DARK);

        cardContainer.add(buildLoginPanel(),           "LOGIN");
        cardContainer.add(buildStudentRegisterPanel(), "STUDENT_REG");
        cardContainer.add(buildFacultyRegisterPanel(), "FACULTY_REG");

        add(cardContainer);
        setVisible(true);
    }

    // ══════════════════════════════════════════════════════════════════════
    // LOGIN PANEL
    // ══════════════════════════════════════════════════════════════════════
    private JPanel buildLoginPanel() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UITheme.BG_DARK);

        // Left decoration strip
        JPanel leftStrip = new JPanel();
        leftStrip.setBackground(UITheme.PRIMARY);
        leftStrip.setPreferredSize(new Dimension(280, 0));
        leftStrip.setLayout(new GridBagLayout());

        JLabel appTitle = new JLabel("<html><center>Society<br>Management<br>System</center></html>");
        appTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        appTitle.setForeground(Color.WHITE);
        appTitle.setHorizontalAlignment(SwingConstants.CENTER);
        leftStrip.add(appTitle);
        root.add(leftStrip, BorderLayout.WEST);

        // Right: form
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(UITheme.BG_DARK);
        form.setBorder(new EmptyBorder(40, 50, 40, 50));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 0, 8, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.weightx = 1;

        gbc.gridy = 0;
        form.add(UITheme.titleLabel("Welcome Back"), gbc);

        gbc.gridy = 1;
        JLabel sub = new JLabel("Sign in to your account");
        sub.setFont(UITheme.FONT_BODY);
        sub.setForeground(UITheme.TEXT_MUTED);
        form.add(sub, gbc);

        gbc.gridy = 2; form.add(Box.createVerticalStrut(10), gbc);

        gbc.gridy = 3; form.add(UITheme.fieldLabel("Email Address"), gbc);
        gbc.gridy = 4; loginEmail = UITheme.styledField(20); form.add(loginEmail, gbc);

        gbc.gridy = 5; form.add(UITheme.fieldLabel("Password"), gbc);
        gbc.gridy = 6; loginPassword = UITheme.styledPasswordField(20); form.add(loginPassword, gbc);

        gbc.gridy = 7; form.add(Box.createVerticalStrut(5), gbc);

        gbc.gridy = 8;
        JButton loginBtn = UITheme.primaryButton("Sign In");
        loginBtn.setPreferredSize(new Dimension(300, 44));
        loginBtn.addActionListener(e -> doLogin());
        form.add(loginBtn, gbc);

        gbc.gridy = 9;
        JPanel linkRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        linkRow.setBackground(UITheme.BG_DARK);
        JLabel newStudent = makeLink("Register as Student");
        newStudent.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                cardLayout.show(cardContainer, "STUDENT_REG");
            }
        });
        JLabel sep = new JLabel("|");
        sep.setForeground(UITheme.TEXT_MUTED);
        JLabel newFaculty = makeLink("Register as Faculty");
        newFaculty.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                cardLayout.show(cardContainer, "FACULTY_REG");
            }
        });
        linkRow.add(newStudent); linkRow.add(sep); linkRow.add(newFaculty);
        form.add(linkRow, gbc);

        root.add(form, BorderLayout.CENTER);
        return root;
    }

    private void doLogin() {
        String email = loginEmail.getText().trim();
        String pass  = new String(loginPassword.getPassword());
        if (email.isEmpty() || pass.isEmpty()) {
            UITheme.showError(this, "Please enter email and password.");
            return;
        }
        User user = DataStore.getInstance().login(email, pass);
        if (user == null) {
            UITheme.showError(this, "Invalid email or password.");
            return;
        }
        dispose();
        if (user instanceof Student) new StudentDashboard((Student) user);
        else if (user instanceof FacultyHead) new FacultyDashboard((FacultyHead) user);
    }

    // ══════════════════════════════════════════════════════════════════════
    // STUDENT REGISTRATION PANEL – UC01
    // ══════════════════════════════════════════════════════════════════════
    private JPanel buildStudentRegisterPanel() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UITheme.BG_DARK);
        root.setBorder(new EmptyBorder(30, 80, 30, 80));

        JPanel form = UITheme.cardPanel();
        form.setLayout(new GridBagLayout());

        GridBagConstraints gbc = formGbc();

        gbc.gridy = 0; gbc.gridwidth = 2;
        form.add(UITheme.titleLabel("Student Registration"), gbc);
        gbc.gridwidth = 1;

        addFormRow(form, gbc, 1, "Full Name",    regName       = UITheme.styledField(15));
        addFormRow(form, gbc, 2, "Email",        regEmail      = UITheme.styledField(15));
        addFormRow(form, gbc, 3, "Password",     regPassword   = UITheme.styledPasswordField(15));
        addFormRow(form, gbc, 4, "Student ID",   regStudentId  = UITheme.styledField(15));
        addFormRow(form, gbc, 5, "Department",   regDept       = UITheme.styledField(15));

        gbc.gridy = 6; gbc.gridx = 0; gbc.gridwidth = 2;
        gbc.insets = new Insets(16, 0, 4, 0);
        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        btnRow.setBackground(UITheme.BG_CARD);

        JButton register = UITheme.successButton("Create Account");
        register.addActionListener(e -> doStudentRegister());

        JButton back = UITheme.primaryButton("Back to Login");
        back.addActionListener(e -> cardLayout.show(cardContainer, "LOGIN"));

        btnRow.add(register); btnRow.add(back);
        form.add(btnRow, gbc);

        root.add(form, BorderLayout.CENTER);
        return root;
    }

    private void doStudentRegister() {
        String name  = regName.getText().trim();
        String email = regEmail.getText().trim();
        String pass  = new String(regPassword.getPassword());
        String sid   = regStudentId.getText().trim();
        String dept  = regDept.getText().trim();

        if (name.isEmpty() || email.isEmpty() || pass.isEmpty()
                || sid.isEmpty() || dept.isEmpty()) {
            UITheme.showError(this, "All fields are mandatory. Please fill every field.");
            return;
        }
        boolean ok = DataStore.getInstance().registerStudent(name, email, pass, sid, dept);
        if (!ok) {
            UITheme.showError(this, "A student with this email is already registered.");
            return;
        }
        UITheme.showSuccess(this, "Account created! You can now log in.");
        clearStudentRegFields();
        cardLayout.show(cardContainer, "LOGIN");
    }

    private void clearStudentRegFields() {
        regName.setText(""); regEmail.setText(""); regPassword.setText("");
        regStudentId.setText(""); regDept.setText("");
    }

    // ══════════════════════════════════════════════════════════════════════
    // FACULTY REGISTRATION PANEL – UC02
    // ══════════════════════════════════════════════════════════════════════
    private JPanel buildFacultyRegisterPanel() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UITheme.BG_DARK);
        root.setBorder(new EmptyBorder(30, 80, 30, 80));

        JPanel form = UITheme.cardPanel();
        form.setLayout(new GridBagLayout());

        GridBagConstraints gbc = formGbc();

        gbc.gridy = 0; gbc.gridwidth = 2;
        form.add(UITheme.titleLabel("Faculty Head Registration"), gbc);
        gbc.gridwidth = 1;

        addFormRow(form, gbc, 1, "Full Name",    facName   = UITheme.styledField(15));
        addFormRow(form, gbc, 2, "Email",        facEmail  = UITheme.styledField(15));
        addFormRow(form, gbc, 3, "Password",     facPassword = UITheme.styledPasswordField(15));
        addFormRow(form, gbc, 4, "Faculty ID",   facId     = UITheme.styledField(15));
        addFormRow(form, gbc, 5, "Designation",  facDesig  = UITheme.styledField(15));

        gbc.gridy = 6; gbc.gridx = 0; gbc.gridwidth = 2;
        gbc.insets = new Insets(16, 0, 4, 0);
        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        btnRow.setBackground(UITheme.BG_CARD);

        JButton register = UITheme.successButton("Create Account");
        register.addActionListener(e -> doFacultyRegister());

        JButton back = UITheme.primaryButton("Back to Login");
        back.addActionListener(e -> cardLayout.show(cardContainer, "LOGIN"));

        btnRow.add(register); btnRow.add(back);
        form.add(btnRow, gbc);

        root.add(form, BorderLayout.CENTER);
        return root;
    }

    private void doFacultyRegister() {
        String name  = facName.getText().trim();
        String email = facEmail.getText().trim();
        String pass  = new String(facPassword.getPassword());
        String fid   = facId.getText().trim();
        String desig = facDesig.getText().trim();

        if (name.isEmpty() || email.isEmpty() || pass.isEmpty()
                || fid.isEmpty() || desig.isEmpty()) {
            UITheme.showError(this, "All fields are mandatory.");
            return;
        }
        boolean ok = DataStore.getInstance().registerFaculty(name, email, pass, fid, desig);
        if (!ok) {
            UITheme.showError(this, "A faculty member with this email is already registered.");
            return;
        }
        UITheme.showSuccess(this, "Faculty account created! You can now log in.");
        facName.setText(""); facEmail.setText(""); facPassword.setText("");
        facId.setText(""); facDesig.setText("");
        cardLayout.show(cardContainer, "LOGIN");
    }

    // ── Layout helpers ─────────────────────────────────────────────────────
    private GridBagConstraints formGbc() {
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 10, 6, 10);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.weightx = 1;
        return g;
    }

    private void addFormRow(JPanel form, GridBagConstraints gbc,
                             int row, String label, JComponent field) {
        gbc.gridy = row; gbc.gridx = 0; gbc.gridwidth = 1; gbc.weightx = 0.3;
        form.add(UITheme.fieldLabel(label + ":"), gbc);
        gbc.gridx = 1; gbc.weightx = 0.7;
        form.add(field, gbc);
    }

    private JLabel makeLink(String text) {
        JLabel lbl = new JLabel("<html><u>" + text + "</u></html>");
        lbl.setFont(UITheme.FONT_SMALL);
        lbl.setForeground(UITheme.ACCENT);
        lbl.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return lbl;
    }
}
