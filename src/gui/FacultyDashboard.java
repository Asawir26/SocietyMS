package gui;

import dao.DataStore;
import models.*;
import utils.UITheme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * FacultyDashboard – main screen for logged-in faculty heads.
 *
 * Tabs cover:
 *   UC05  – Approve / Reject Membership Requests
 *   UC15  – Add Event Details
 *   UC07  – View all Events
 */
public class FacultyDashboard extends JFrame {

    private final FacultyHead faculty;
    private final DataStore db = DataStore.getInstance();
    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("dd MMM yyyy  HH:mm");

    public FacultyDashboard(FacultyHead faculty) {
        this.faculty = faculty;
        setTitle("Society Management System – Faculty Head");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1050, 680);
        setLocationRelativeTo(null);
        getContentPane().setBackground(UITheme.BG_DARK);

        setLayout(new BorderLayout());
        add(buildHeader(), BorderLayout.NORTH);
        add(buildTabs(),   BorderLayout.CENTER);

        setVisible(true);
    }

    // ── Header ─────────────────────────────────────────────────────────────
    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(UITheme.PRIMARY);
        header.setBorder(new EmptyBorder(14, 24, 14, 24));

        JLabel title = new JLabel("Society Management System");
        title.setFont(UITheme.FONT_HEADER);
        title.setForeground(Color.WHITE);
        header.add(title, BorderLayout.WEST);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        right.setBackground(UITheme.PRIMARY);

        Society managed = db.getSocietyById(faculty.getManagedSocietyId());
        String societyLabel = (managed != null) ? "  |  " + managed.getName() : "";
        JLabel welcome = new JLabel("🎓  " + faculty.getName()
                + "  [" + faculty.getDesignation() + "]" + societyLabel);
        welcome.setFont(UITheme.FONT_BODY);
        welcome.setForeground(UITheme.TEXT_MUTED);
        right.add(welcome);

        JButton logout = UITheme.dangerButton("Logout");
        logout.setPreferredSize(new Dimension(90, 34));
        logout.addActionListener(e -> { dispose(); new LoginWindow(); });
        right.add(logout);

        header.add(right, BorderLayout.EAST);
        return header;
    }

    // ── Tabs ───────────────────────────────────────────────────────────────
    private JTabbedPane buildTabs() {
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(UITheme.FONT_LABEL);
        tabs.setBackground(UITheme.BG_DARK);
        tabs.setForeground(UITheme.TEXT_WHITE);

        tabs.addTab("📥  Membership Requests", buildRequestsTab());
        tabs.addTab("➕  Create Event",         buildCreateEventTab());
        tabs.addTab("📅  View All Events",      buildViewEventsTab());

        return tabs;
    }

    // ══════════════════════════════════════════════════════════════════════
    // TAB 1 – UC05: Approve / Reject Membership Requests
    // ══════════════════════════════════════════════════════════════════════
    private JPanel buildRequestsTab() {
        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBackground(UITheme.BG_DARK);
        root.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Check if faculty manages a society
        Society managed = db.getSocietyById(faculty.getManagedSocietyId());

        if (managed == null) {
            JLabel noSociety = new JLabel("You are not assigned to manage any society yet.");
            noSociety.setFont(UITheme.FONT_HEADER);
            noSociety.setForeground(UITheme.TEXT_MUTED);
            noSociety.setHorizontalAlignment(SwingConstants.CENTER);
            root.add(noSociety, BorderLayout.CENTER);
            return root;
        }

        JLabel heading = new JLabel("Pending Requests for: " + managed.getName());
        heading.setFont(UITheme.FONT_HEADER);
        heading.setForeground(UITheme.TEXT_WHITE);
        heading.setBorder(new EmptyBorder(0, 0, 10, 0));
        root.add(heading, BorderLayout.NORTH);

        // Table
        String[] cols = {"Request ID", "Student Name", "Status", "Approve", "Reject"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };

        List<MembershipRequest> pending = db.getPendingRequestsForSociety(managed.getSocietyId());
        if (pending.isEmpty()) {
            model.addRow(new Object[]{"No pending requests", "", "", "", ""});
        }
        for (MembershipRequest r : pending) {
            model.addRow(new Object[]{
                    r.getRequestId(), r.getStudentName(),
                    "⏳ Pending", "✅ Approve", "❌ Reject"
            });
        }

        JTable table = styledTable(model);

        // Button renderer/editor in Approve column
        table.getColumn("Approve").setCellRenderer(new ButtonRenderer(UITheme.SUCCESS));
        table.getColumn("Approve").setCellEditor(
                new ButtonEditor(new JCheckBox(), "✅ Approve", UITheme.SUCCESS, () -> {
                    int row = table.getSelectedRow();
                    if (row < 0 || model.getValueAt(row, 0).equals("No pending requests")) return;
                    int reqId = (int) model.getValueAt(row, 0);
                    db.updateRequestStatus(reqId, MembershipRequest.Status.APPROVED);
                    model.removeRow(row);
                    UITheme.showSuccess(root, "Application APPROVED. Student notified.");
                }));

        table.getColumn("Reject").setCellRenderer(new ButtonRenderer(UITheme.DANGER));
        table.getColumn("Reject").setCellEditor(
                new ButtonEditor(new JCheckBox(), "❌ Reject", UITheme.DANGER, () -> {
                    int row = table.getSelectedRow();
                    if (row < 0 || model.getValueAt(row, 0).equals("No pending requests")) return;
                    int reqId = (int) model.getValueAt(row, 0);
                    db.updateRequestStatus(reqId, MembershipRequest.Status.REJECTED);
                    model.removeRow(row);
                    UITheme.showSuccess(root, "Application REJECTED. Student notified.");
                }));

        JScrollPane scroll = new JScrollPane(table);
        styleScrollPane(scroll);
        root.add(scroll, BorderLayout.CENTER);

        return root;
    }

    // ══════════════════════════════════════════════════════════════════════
    // TAB 2 – UC15: Create / Add Event
    // ══════════════════════════════════════════════════════════════════════
    private JPanel buildCreateEventTab() {
        JPanel root = new JPanel(new GridBagLayout());
        root.setBackground(UITheme.BG_DARK);
        root.setBorder(new EmptyBorder(20, 80, 20, 80));

        JPanel form = UITheme.cardPanel();
        form.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridy = 0; gbc.gridx = 0; gbc.gridwidth = 2;
        form.add(UITheme.titleLabel("Create New Event"), gbc);
        gbc.gridwidth = 1;

        JTextField titleF  = UITheme.styledField(20);
        JTextField descF   = UITheme.styledField(20);
        JTextField venueF  = UITheme.styledField(20);
        JTextField capF    = UITheme.styledField(20);
        // Date/Time: user enters in format "dd/MM/yyyy HH:mm"
        JTextField dtF     = UITheme.styledField(20);
        dtF.setToolTipText("Format: dd/MM/yyyy HH:mm  e.g.  25/12/2025 14:00");

        addRow(form, gbc, 1, "Event Title:", titleF);
        addRow(form, gbc, 2, "Description:", descF);
        addRow(form, gbc, 3, "Venue:", venueF);
        addRow(form, gbc, 4, "Capacity:", capF);
        addRow(form, gbc, 5, "Date & Time\n(dd/MM/yyyy HH:mm):", dtF);

        gbc.gridy = 6; gbc.gridx = 0; gbc.gridwidth = 2;
        gbc.insets = new Insets(18, 10, 8, 10);
        JButton createBtn = UITheme.successButton("Create Event");
        createBtn.setPreferredSize(new Dimension(200, 44));
        createBtn.addActionListener(e -> {
            String t   = titleF.getText().trim();
            String d   = descF.getText().trim();
            String v   = venueF.getText().trim();
            String cap = capF.getText().trim();
            String dt  = dtF.getText().trim();

            if (t.isEmpty() || v.isEmpty() || cap.isEmpty() || dt.isEmpty()) {
                UITheme.showError(root, "Title, Venue, Capacity and Date/Time are required.");
                return;
            }
            int capacity;
            try { capacity = Integer.parseInt(cap); }
            catch (NumberFormatException ex) {
                UITheme.showError(root, "Capacity must be a number."); return;
            }
            LocalDateTime dateTime;
            try {
                DateTimeFormatter dtFmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
                dateTime = LocalDateTime.parse(dt, dtFmt);
            } catch (Exception ex) {
                UITheme.showError(root, "Invalid date/time format. Use dd/MM/yyyy HH:mm"); return;
            }

            Society managed = db.getSocietyById(faculty.getManagedSocietyId());
            int societyId = (managed != null) ? managed.getSocietyId() : -1;

            boolean ok = db.addEvent(t, d, dateTime, v, societyId, capacity);
            if (ok) {
                UITheme.showSuccess(root, "Event \"" + t + "\" created successfully!");
                titleF.setText(""); descF.setText(""); venueF.setText("");
                capF.setText(""); dtF.setText("");
            } else {
                UITheme.showError(root, "Failed to create event. Check all fields.");
            }
        });
        form.add(createBtn, gbc);

        GridBagConstraints outerGbc = new GridBagConstraints();
        outerGbc.fill = GridBagConstraints.BOTH;
        outerGbc.weightx = 1; outerGbc.weighty = 1;
        root.add(form, outerGbc);
        return root;
    }

    // ══════════════════════════════════════════════════════════════════════
    // TAB 3 – UC07: View Events
    // ══════════════════════════════════════════════════════════════════════
    private JPanel buildViewEventsTab() {
        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBackground(UITheme.BG_DARK);
        root.setBorder(new EmptyBorder(20, 20, 20, 20));

        String[] cols = {"Title", "Description", "Date & Time", "Venue", "Capacity", "Registered"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };

        List<models.Event> events = db.getAllEvents();
        for (models.Event ev : events) {
            model.addRow(new Object[]{
                    ev.getTitle(), ev.getDescription(),
                    ev.getDateTime().format(FMT),
                    ev.getVenue(), ev.getCapacity(), ev.getRegisteredCount()
            });
        }

        JTable table = styledTable(model);
        JScrollPane scroll = new JScrollPane(table);
        styleScrollPane(scroll);
        root.add(scroll, BorderLayout.CENTER);
        return root;
    }

    // ── Helpers ────────────────────────────────────────────────────────────
    private void addRow(JPanel p, GridBagConstraints gbc, int row, String lbl, JComponent field) {
        gbc.gridy = row; gbc.gridx = 0; gbc.weightx = 0.35;
        p.add(UITheme.fieldLabel(lbl), gbc);
        gbc.gridx = 1; gbc.weightx = 0.65;
        p.add(field, gbc);
    }

    private JTable styledTable(DefaultTableModel model) {
        JTable t = new JTable(model);
        t.setFont(UITheme.FONT_BODY);
        t.setForeground(UITheme.TEXT_WHITE);
        t.setBackground(UITheme.BG_CARD);
        t.setGridColor(UITheme.BORDER_COLOR);
        t.setRowHeight(38);
        t.setSelectionBackground(UITheme.ACCENT);
        t.setSelectionForeground(Color.WHITE);
        t.setShowHorizontalLines(true);
        t.setShowVerticalLines(false);

        JTableHeader header = t.getTableHeader();
        header.setFont(UITheme.FONT_LABEL);
        header.setBackground(UITheme.PRIMARY);
        header.setForeground(Color.WHITE);

        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < t.getColumnCount(); i++)
            t.getColumnModel().getColumn(i).setCellRenderer(center);
        return t;
    }

    private void styleScrollPane(JScrollPane sp) {
        sp.getViewport().setBackground(UITheme.BG_CARD);
        sp.setBorder(BorderFactory.createLineBorder(UITheme.BORDER_COLOR));
    }

    // ══════════════════════════════════════════════════════════════════════
    // Inner classes: Button renderer + editor for table action buttons
    // ══════════════════════════════════════════════════════════════════════
    static class ButtonRenderer extends JButton implements TableCellRenderer {
        ButtonRenderer(Color bg) {
            setOpaque(true);
            setBackground(bg);
            setForeground(Color.WHITE);
            setFont(UITheme.FONT_SMALL);
            setBorderPainted(false);
        }
        public Component getTableCellRendererComponent(
                JTable table, Object value, boolean isSelected,
                boolean hasFocus, int row, int column) {
            setText(value == null ? "" : value.toString());
            return this;
        }
    }

    static class ButtonEditor extends DefaultCellEditor {
        private final JButton button;
        private final Runnable action;

        ButtonEditor(JCheckBox checkBox, String label, Color bg, Runnable action) {
            super(checkBox);
            this.action = action;
            button = new JButton(label);
            button.setOpaque(true);
            button.setBackground(bg);
            button.setForeground(Color.WHITE);
            button.setFont(UITheme.FONT_SMALL);
            button.setBorderPainted(false);
            button.addActionListener(e -> {
                fireEditingStopped();
                action.run();
            });
        }

        public Component getTableCellEditorComponent(
                JTable table, Object value, boolean isSelected, int row, int column) {
            return button;
        }

        public Object getCellEditorValue() { return button.getText(); }
    }
}
