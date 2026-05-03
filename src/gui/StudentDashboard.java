package gui;

import dao.DataStore;
import models.*;
import utils.UITheme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.*;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * StudentDashboard – main screen for logged-in students.
 *
 * Tabs cover:
 *   UC03 – View Recruiting Societies
 *   UC04 – Apply to Join Society
 *   UC07 – View Events
 *   UC11 – Register for Event
 *   My Applications status
 */
public class StudentDashboard extends JFrame {

    private final Student student;
    private final DataStore db = DataStore.getInstance();
    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("dd MMM yyyy  HH:mm");

    public StudentDashboard(Student student) {
        this.student = student;
        setTitle("Society Management System – Student");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1050, 680);
        setLocationRelativeTo(null);
        getContentPane().setBackground(UITheme.BG_DARK);

        setLayout(new BorderLayout());
        add(buildHeader(), BorderLayout.NORTH);
        add(buildTabs(),   BorderLayout.CENTER);

        setVisible(true);
    }

    // ── Header bar ─────────────────────────────────────────────────────────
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

        JLabel welcome = new JLabel("👤  " + student.getName()
                + "  |  " + student.getDepartment());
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

    // ── Tabbed content ─────────────────────────────────────────────────────
    private JTabbedPane buildTabs() {
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(UITheme.FONT_LABEL);
        tabs.setBackground(UITheme.BG_DARK);
        tabs.setForeground(UITheme.TEXT_WHITE);

        tabs.addTab("🏛  Societies",          buildSocietiesTab());
        tabs.addTab("📅  Events",             buildEventsTab());
        tabs.addTab("📋  My Applications",    buildApplicationsTab());

        return tabs;
    }

    // ══════════════════════════════════════════════════════════════════════
    // TAB 1 – UC03 + UC04: View recruiting societies & apply
    // ══════════════════════════════════════════════════════════════════════
    private JPanel buildSocietiesTab() {
        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBackground(UITheme.BG_DARK);
        root.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Table model
        String[] cols = {"Society Name", "Description", "Status"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };

        List<Society> societies = db.getAllSocieties();
        for (Society s : societies) {
            model.addRow(new Object[]{
                    s.getName(),
                    s.getDescription(),
                    s.isRecruiting() ? "✅ Recruiting" : "🔒 Closed"
            });
        }

        JTable table = styledTable(model);
        JScrollPane scroll = new JScrollPane(table);
        styleScrollPane(scroll);
        root.add(scroll, BorderLayout.CENTER);

        // Apply section at bottom
        JPanel applyPanel = UITheme.cardPanel();
        applyPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 8));

        applyPanel.add(UITheme.fieldLabel("Select Society to Apply:"));
        JComboBox<String> societyCombo = new JComboBox<>();
        societyCombo.setFont(UITheme.FONT_BODY);
        societyCombo.setBackground(UITheme.BG_FIELD);
        societyCombo.setForeground(UITheme.TEXT_WHITE);
        for (Society s : db.getRecruitingSocieties()) {
            societyCombo.addItem(s.getSocietyId() + " – " + s.getName());
        }
        applyPanel.add(societyCombo);

        JButton applyBtn = UITheme.successButton("Apply Now");
        applyBtn.setPreferredSize(new Dimension(130, 38));
        applyBtn.addActionListener(e -> {
            String selected = (String) societyCombo.getSelectedItem();
            if (selected == null) { UITheme.showError(root, "No recruiting societies."); return; }
            int societyId = Integer.parseInt(selected.split(" – ")[0]);
            String result = db.applyToSociety(student.getUserId(), societyId);
            if ("SUCCESS".equals(result))
                UITheme.showSuccess(root, "Application submitted! Awaiting approval.");
            else
                UITheme.showError(root, result);
        });
        applyPanel.add(applyBtn);

        root.add(applyPanel, BorderLayout.SOUTH);
        return root;
    }

    // ══════════════════════════════════════════════════════════════════════
    // TAB 2 – UC07 + UC11: View events & register
    // ══════════════════════════════════════════════════════════════════════
    private JPanel buildEventsTab() {
        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBackground(UITheme.BG_DARK);
        root.setBorder(new EmptyBorder(20, 20, 20, 20));

        String[] cols = {"Event", "Description", "Date & Time", "Venue", "Spots Left"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };

        List<models.Event> events = db.getUpcomingEvents();
        if (events.isEmpty()) {
            model.addRow(new Object[]{"No upcoming events", "", "", "", ""});
        }
        for (models.Event ev : events) {
            int spotsLeft = ev.getCapacity() - ev.getRegisteredCount();
            model.addRow(new Object[]{
                    ev.getTitle(),
                    ev.getDescription(),
                    ev.getDateTime().format(FMT),
                    ev.getVenue(),
                    spotsLeft <= 0 ? "FULL" : spotsLeft + " seats"
            });
        }

        JTable table = styledTable(model);
        JScrollPane scroll = new JScrollPane(table);
        styleScrollPane(scroll);
        root.add(scroll, BorderLayout.CENTER);

        // Register section
        JPanel regPanel = UITheme.cardPanel();
        regPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 8));
        regPanel.add(UITheme.fieldLabel("Select Event to Register:"));

        JComboBox<String> eventCombo = new JComboBox<>();
        eventCombo.setFont(UITheme.FONT_BODY);
        eventCombo.setBackground(UITheme.BG_FIELD);
        eventCombo.setForeground(UITheme.TEXT_WHITE);
        for (models.Event ev : events) {
            eventCombo.addItem(ev.getEventId() + " – " + ev.getTitle());
        }
        regPanel.add(eventCombo);

        JButton regBtn = UITheme.successButton("Register");
        regBtn.setPreferredSize(new Dimension(120, 38));
        regBtn.addActionListener(e -> {
            String selected = (String) eventCombo.getSelectedItem();
            if (selected == null) { UITheme.showError(root, "No events available."); return; }
            int eventId = Integer.parseInt(selected.split(" – ")[0]);
            String result = db.registerForEvent(student.getUserId(), eventId);
            if ("SUCCESS".equals(result))
                UITheme.showSuccess(root, "Registered for event successfully!");
            else
                UITheme.showError(root, result);
        });
        regPanel.add(regBtn);

        root.add(regPanel, BorderLayout.SOUTH);
        return root;
    }

    // ══════════════════════════════════════════════════════════════════════
    // TAB 3 – My Applications status
    // ══════════════════════════════════════════════════════════════════════
    private JPanel buildApplicationsTab() {
        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBackground(UITheme.BG_DARK);
        root.setBorder(new EmptyBorder(20, 20, 20, 20));

        String[] cols = {"Society", "Status"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };

        List<MembershipRequest> reqs = db.getRequestsForStudent(student.getUserId());
        if (reqs.isEmpty()) {
            model.addRow(new Object[]{"No applications yet", ""});
        }
        for (MembershipRequest r : reqs) {
            String statusIcon = switch (r.getStatus()) {
                case PENDING  -> "⏳ Pending";
                case APPROVED -> "✅ Approved";
                case REJECTED -> "❌ Rejected";
            };
            model.addRow(new Object[]{ r.getSocietyName(), statusIcon });
        }

        JTable table = styledTable(model);
        JScrollPane scroll = new JScrollPane(table);
        styleScrollPane(scroll);
        root.add(scroll, BorderLayout.CENTER);

        // Refresh button
        JButton refresh = UITheme.primaryButton("🔄  Refresh");
        refresh.setPreferredSize(new Dimension(140, 38));
        refresh.addActionListener(e -> {
            model.setRowCount(0);
            List<MembershipRequest> fresh = db.getRequestsForStudent(student.getUserId());
            if (fresh.isEmpty()) { model.addRow(new Object[]{"No applications yet", ""}); return; }
            for (MembershipRequest r : fresh) {
                String si = switch (r.getStatus()) {
                    case PENDING -> "⏳ Pending"; case APPROVED -> "✅ Approved";
                    case REJECTED -> "❌ Rejected";
                };
                model.addRow(new Object[]{ r.getSocietyName(), si });
            }
        });

        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        south.setBackground(UITheme.BG_DARK);
        south.add(refresh);
        root.add(south, BorderLayout.SOUTH);

        return root;
    }

    // ── Styling helpers ────────────────────────────────────────────────────
    private JTable styledTable(DefaultTableModel model) {
        JTable t = new JTable(model);
        t.setFont(UITheme.FONT_BODY);
        t.setForeground(UITheme.TEXT_WHITE);
        t.setBackground(UITheme.BG_CARD);
        t.setGridColor(UITheme.BORDER_COLOR);
        t.setRowHeight(36);
        t.setSelectionBackground(UITheme.ACCENT);
        t.setSelectionForeground(Color.WHITE);
        t.setShowHorizontalLines(true);
        t.setShowVerticalLines(false);

        JTableHeader header = t.getTableHeader();
        header.setFont(UITheme.FONT_LABEL);
        header.setBackground(UITheme.PRIMARY);
        header.setForeground(Color.WHITE);
        header.setBorder(BorderFactory.createEmptyBorder());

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
}
