import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;

/**
 * Student Grade Tracker — Java Swing GUI
 * CodeAlpha Java Programming Internship
 * Author: Pranav Jayawant Kadam
 */
public class StudentGradeTracker extends JFrame {

    // ── Data ──────────────────────────────────────────────────────────
    private final List<Student> students = new ArrayList<>();
    private final List<String>  subjects = new ArrayList<>();

    // ── Color Palette ─────────────────────────────────────────────────
    private static final Color BG_DARK   = new Color(18,  18,  35);
    private static final Color BG_PANEL  = new Color(28,  28,  50);
    private static final Color BG_CARD   = new Color(38,  38,  68);
    private static final Color ACCENT    = new Color(99, 179, 237);
    private static final Color ACCENT2   = new Color(154, 117, 234);
    private static final Color GREEN     = new Color(72, 199, 142);
    private static final Color RED       = new Color(252, 110,  81);
    private static final Color GOLD      = new Color(255, 213,  79);
    private static final Color TEXT_MAIN = new Color(230, 230, 255);
    private static final Color TEXT_DIM  = new Color(140, 140, 180);

    // ── Widgets (need class-level access) ─────────────────────────────
    private JTable  gradeTable;
    private DefaultTableModel tableModel;
    private JTextArea summaryArea;
    private JLabel  topperLabel;
    private JLabel  classAvgLabel;
    private JLabel  studentCountLabel;

    // ── Constructor ───────────────────────────────────────────────────
    public StudentGradeTracker() {
        setTitle("Student Grade Tracker  •  CodeAlpha");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1050, 700);
        setMinimumSize(new Dimension(900, 600));
        setLocationRelativeTo(null);

        // Default subjects
        subjects.addAll(Arrays.asList("Mathematics", "Science", "English", "History", "Computer Science"));

        buildUI();
        refreshTable();
        refreshSummary();
    }

    // ══════════════════════════════════════════════════════════════════
    //  UI CONSTRUCTION
    // ══════════════════════════════════════════════════════════════════
    private void buildUI() {
        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(BG_DARK);

        root.add(buildHeader(), BorderLayout.NORTH);
        root.add(buildCenter(), BorderLayout.CENTER);
        root.add(buildToolbar(), BorderLayout.SOUTH);

        setContentPane(root);
    }

    // ── Header ────────────────────────────────────────────────────────
    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BG_PANEL);
        header.setBorder(BorderFactory.createEmptyBorder(14, 20, 14, 20));

        JLabel title = new JLabel("🎓 Student Grade Tracker");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(ACCENT);

        JPanel stats = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 0));
        stats.setOpaque(false);

        studentCountLabel = statLabel("Students: 0");
        classAvgLabel     = statLabel("Class Avg: —");
        topperLabel       = statLabel("Topper: —");

        stats.add(studentCountLabel);
        stats.add(statDivider());
        stats.add(classAvgLabel);
        stats.add(statDivider());
        stats.add(topperLabel);

        header.add(title, BorderLayout.WEST);
        header.add(stats,  BorderLayout.EAST);
        return header;
    }

    private JLabel statLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        l.setForeground(TEXT_DIM);
        return l;
    }

    private JLabel statDivider() {
        JLabel d = new JLabel("│");
        d.setForeground(new Color(60, 60, 90));
        return d;
    }

    // ── Center (table + summary) ──────────────────────────────────────
    private JSplitPane buildCenter() {
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
                buildTablePanel(), buildSummaryPanel());
        split.setDividerLocation(640);
        split.setDividerSize(4);
        split.setBorder(null);
        split.setBackground(BG_DARK);
        return split;
    }

    // ── Grade Table ───────────────────────────────────────────────────
    private JPanel buildTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 0));
        panel.setBackground(BG_DARK);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 5));

        // Section title
        JLabel lbl = sectionLabel("📋 Student Grades");
        panel.add(lbl, BorderLayout.NORTH);

        // Table
        tableModel = new DefaultTableModel() {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        refreshColumns();

        gradeTable = new JTable(tableModel);
        styleTable(gradeTable);

        JScrollPane scroll = new JScrollPane(gradeTable);
        styleScrollPane(scroll);
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    private void styleTable(JTable t) {
        t.setBackground(BG_CARD);
        t.setForeground(TEXT_MAIN);
        t.setGridColor(new Color(50, 50, 80));
        t.setRowHeight(30);
        t.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        t.setSelectionBackground(new Color(70, 70, 120));
        t.setSelectionForeground(Color.WHITE);
        t.setShowHorizontalLines(true);
        t.setShowVerticalLines(true);
        t.setIntercellSpacing(new Dimension(1, 1));

        // Header
        JTableHeader hdr = t.getTableHeader();
        hdr.setBackground(BG_PANEL);
        hdr.setForeground(ACCENT);
        hdr.setFont(new Font("Segoe UI", Font.BOLD, 13));
        hdr.setPreferredSize(new Dimension(hdr.getWidth(), 35));
    }

    private void styleScrollPane(JScrollPane s) {
        s.setBackground(BG_CARD);
        s.getViewport().setBackground(BG_CARD);
        s.setBorder(BorderFactory.createLineBorder(new Color(50, 50, 80)));
    }

    // ── Summary Panel ─────────────────────────────────────────────────
    private JPanel buildSummaryPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 0));
        panel.setBackground(BG_DARK);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 5, 0, 10));

        JLabel lbl = sectionLabel("📊 Class Summary");
        panel.add(lbl, BorderLayout.NORTH);

        summaryArea = new JTextArea();
        summaryArea.setEditable(false);
        summaryArea.setBackground(BG_CARD);
        summaryArea.setForeground(TEXT_MAIN);
        summaryArea.setFont(new Font("Consolas", Font.PLAIN, 13));
        summaryArea.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        summaryArea.setLineWrap(false);

        JScrollPane scroll = new JScrollPane(summaryArea);
        styleScrollPane(scroll);
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    private JLabel sectionLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", Font.BOLD, 14));
        l.setForeground(ACCENT2);
        l.setBorder(BorderFactory.createEmptyBorder(0, 4, 8, 0));
        return l;
    }

    // ── Toolbar ───────────────────────────────────────────────────────
    private JPanel buildToolbar() {
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 10));
        bar.setBackground(BG_PANEL);
        bar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(50, 50, 80)));

        bar.add(toolBtn("➕ Add Student",   ACCENT,  e -> doAddStudent()));
        bar.add(toolBtn("📝 Add Grade",     GREEN,   e -> doAddGrade()));
        bar.add(toolBtn("📚 Add Subject",   ACCENT2, e -> doAddSubject()));
        bar.add(toolBtn("🔍 Search",        GOLD,    e -> doSearch()));
        bar.add(toolBtn("🗑 Remove Student", RED,    e -> doRemoveStudent()));
        bar.add(toolBtn("🔄 Refresh",       TEXT_DIM, e -> { refreshTable(); refreshSummary(); }));

        return bar;
    }

    private JButton toolBtn(String text, Color fg, ActionListener al) {
        JButton b = new JButton(text);
        b.setForeground(fg);
        b.setBackground(BG_CARD);
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(fg.darker(), 1),
                BorderFactory.createEmptyBorder(7, 16, 7, 16)));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.addActionListener(al);
        // Hover effect
        b.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { b.setBackground(fg.darker().darker()); }
            @Override public void mouseExited(MouseEvent e)  { b.setBackground(BG_CARD); }
        });
        return b;
    }

    // ══════════════════════════════════════════════════════════════════
    //  ACTIONS
    // ══════════════════════════════════════════════════════════════════

    // ── Add Student ───────────────────────────────────────────────────
    private void doAddStudent() {
        String name = JOptionPane.showInputDialog(this,
                "Enter student name:", "Add Student", JOptionPane.PLAIN_MESSAGE);
        if (name == null || name.trim().isEmpty()) return;
        name = name.trim();

        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) {
                showError("A student named \"" + name + "\" already exists.");
                return;
            }
        }

        students.add(new Student(name));
        refreshTable();
        refreshSummary();
        showInfo("Student \"" + name + "\" added successfully!");
    }

    // ── Add Grade ─────────────────────────────────────────────────────
    private void doAddGrade() {
        if (students.isEmpty()) { showError("No students yet. Add a student first."); return; }
        if (subjects.isEmpty()) { showError("No subjects defined.");                  return; }

        // Pick student
        String[] names = students.stream().map(Student::getName).toArray(String[]::new);
        String chosen = (String) JOptionPane.showInputDialog(this,
                "Select student:", "Add Grade",
                JOptionPane.PLAIN_MESSAGE, null, names, names[0]);
        if (chosen == null) return;

        Student student = students.stream().filter(s -> s.getName().equals(chosen))
                .findFirst().orElse(null);
        if (student == null) return;

        // Pick subject
        String[] subs = subjects.toArray(new String[0]);
        String subject = (String) JOptionPane.showInputDialog(this,
                "Select subject:", "Add Grade",
                JOptionPane.PLAIN_MESSAGE, null, subs, subs[0]);
        if (subject == null) return;

        // Enter grade
        String gradeStr = JOptionPane.showInputDialog(this,
                "Enter grade for " + chosen + " in " + subject + " (0–100):",
                "Add Grade", JOptionPane.PLAIN_MESSAGE);
        if (gradeStr == null || gradeStr.trim().isEmpty()) return;

        double grade;
        try {
            grade = Double.parseDouble(gradeStr.trim());
            if (grade < 0 || grade > 100) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            showError("Please enter a valid number between 0 and 100.");
            return;
        }

        student.addGrade(subject, grade);
        refreshTable();
        refreshSummary();
        showInfo("Grade " + grade + " added for " + chosen + " in " + subject + ".");
    }

    // ── Add Subject ───────────────────────────────────────────────────
    private void doAddSubject() {
        String sub = JOptionPane.showInputDialog(this,
                "Enter new subject name:", "Add Subject", JOptionPane.PLAIN_MESSAGE);
        if (sub == null || sub.trim().isEmpty()) return;
        sub = sub.trim();
        if (subjects.contains(sub)) { showError("Subject already exists."); return; }

        subjects.add(sub);
        refreshColumns();
        refreshTable();
        showInfo("Subject \"" + sub + "\" added.");
    }

    // ── Search ────────────────────────────────────────────────────────
    private void doSearch() {
        if (students.isEmpty()) { showError("No students to search."); return; }

        String query = JOptionPane.showInputDialog(this,
                "Enter student name to search:", "Search", JOptionPane.PLAIN_MESSAGE);
        if (query == null || query.trim().isEmpty()) return;

        Optional<Student> found = students.stream()
                .filter(s -> s.getName().toLowerCase().contains(query.trim().toLowerCase()))
                .findFirst();

        if (found.isEmpty()) {
            showInfo("No student found matching \"" + query + "\".");
            return;
        }

        Student s = found.get();
        StringBuilder sb = new StringBuilder();
        sb.append("═══════════════════════════════\n");
        sb.append("  Student : ").append(s.getName()).append("\n");
        sb.append("═══════════════════════════════\n");
        if (s.getGrades().isEmpty()) {
            sb.append("  No grades recorded yet.\n");
        } else {
            for (Map.Entry<String, Double> e : s.getGrades().entrySet()) {
                sb.append(String.format("  %-20s : %.1f%n", e.getKey(), e.getValue()));
            }
            sb.append("───────────────────────────────\n");
            sb.append(String.format("  Average  : %.2f  (%s)%n", s.getAverage(), s.getLetterGrade()));
            sb.append(String.format("  Highest  : %.1f%n", s.getHighest()));
            sb.append(String.format("  Lowest   : %.1f%n", s.getLowest()));
        }
        sb.append("═══════════════════════════════");

        JTextArea ta = new JTextArea(sb.toString());
        ta.setFont(new Font("Consolas", Font.PLAIN, 13));
        ta.setEditable(false);
        ta.setBackground(BG_CARD);
        ta.setForeground(TEXT_MAIN);
        ta.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        JOptionPane.showMessageDialog(this, new JScrollPane(ta),
                "Student Report — " + s.getName(), JOptionPane.PLAIN_MESSAGE);
    }

    // ── Remove Student ────────────────────────────────────────────────
    private void doRemoveStudent() {
        if (students.isEmpty()) { showError("No students to remove."); return; }

        String[] names = students.stream().map(Student::getName).toArray(String[]::new);
        String chosen = (String) JOptionPane.showInputDialog(this,
                "Select student to remove:", "Remove Student",
                JOptionPane.PLAIN_MESSAGE, null, names, names[0]);
        if (chosen == null) return;

        int confirm = JOptionPane.showConfirmDialog(this,
                "Remove \"" + chosen + "\" and all their grades?",
                "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        students.removeIf(s -> s.getName().equals(chosen));
        refreshTable();
        refreshSummary();
        showInfo("\"" + chosen + "\" removed.");
    }

    // ══════════════════════════════════════════════════════════════════
    //  REFRESH HELPERS
    // ══════════════════════════════════════════════════════════════════

    private void refreshColumns() {
        tableModel.setColumnCount(0);
        tableModel.addColumn("Student Name");
        for (String sub : subjects) tableModel.addColumn(sub);
        tableModel.addColumn("Average");
        tableModel.addColumn("Grade");
        tableModel.addColumn("Highest");
        tableModel.addColumn("Lowest");
    }

    private void refreshTable() {
        refreshColumns();
        tableModel.setRowCount(0);

        for (Student s : students) {
            Object[] row = new Object[subjects.size() + 5];
            row[0] = s.getName();
            int i = 1;
            for (String sub : subjects) {
                Double g = s.getGrades().get(sub);
                row[i++] = (g != null) ? String.format("%.1f", g) : "—";
            }
            row[i++] = String.format("%.2f", s.getAverage());
            row[i++] = s.getLetterGrade();
            row[i++] = String.format("%.1f", s.getHighest());
            row[i]   = String.format("%.1f", s.getLowest());
            tableModel.addRow(row);
        }

        // Color-code the "Grade" column
        int gradeCol = subjects.size() + 2;
        gradeTable.getColumnModel().getColumn(gradeCol).setCellRenderer(new GradeColorRenderer());
    }

    private void refreshSummary() {
        studentCountLabel.setText("Students: " + students.size());

        if (students.isEmpty()) {
            classAvgLabel.setText("Class Avg: —");
            topperLabel.setText("Topper: —");
            summaryArea.setText("No students added yet.\n\nUse the buttons below to get started!");
            return;
        }

        double classAvg = students.stream().mapToDouble(Student::getAverage).average().orElse(0);
        Student topper  = students.stream().max(Comparator.comparingDouble(Student::getAverage)).orElse(null);

        classAvgLabel.setText(String.format("Class Avg: %.2f", classAvg));
        topperLabel.setText("Topper: " + (topper != null ? topper.getName() : "—"));

        StringBuilder sb = new StringBuilder();
        sb.append("╔══════════════════════════════════╗\n");
        sb.append("║        CLASS SUMMARY REPORT      ║\n");
        sb.append("╚══════════════════════════════════╝\n\n");
        sb.append(String.format("  Total Students  : %d%n", students.size()));
        sb.append(String.format("  Class Average   : %.2f%n", classAvg));
        if (topper != null) {
            sb.append(String.format("  Class Topper    : %s (%.2f)%n",
                    topper.getName(), topper.getAverage()));
        }

        // Grade distribution
        long aPlusCount = students.stream().filter(s -> s.getLetterGrade().equals("A+")).count();
        long aCount     = students.stream().filter(s -> s.getLetterGrade().equals("A")).count();
        long bCount     = students.stream().filter(s -> s.getLetterGrade().equals("B")).count();
        long cCount     = students.stream().filter(s -> s.getLetterGrade().equals("C")).count();
        long dCount     = students.stream().filter(s -> s.getLetterGrade().equals("D")).count();
        long fCount     = students.stream().filter(s -> s.getLetterGrade().equals("F")).count();

        sb.append("\n  ── Grade Distribution ──────────\n");
        sb.append(String.format("  A+ (90–100) : %d student(s)%n", aPlusCount));
        sb.append(String.format("  A  (80–89)  : %d student(s)%n", aCount));
        sb.append(String.format("  B  (70–79)  : %d student(s)%n", bCount));
        sb.append(String.format("  C  (60–69)  : %d student(s)%n", cCount));
        sb.append(String.format("  D  (50–59)  : %d student(s)%n", dCount));
        sb.append(String.format("  F  (<50)    : %d student(s)%n", fCount));

        sb.append("\n  ── Individual Averages ─────────\n");
        students.stream()
                .sorted(Comparator.comparingDouble(Student::getAverage).reversed())
                .forEach(s -> sb.append(String.format(
                        "  %-16s : %5.2f  %s%n",
                        s.getName(), s.getAverage(), s.getLetterGrade())));

        summaryArea.setText(sb.toString());
        summaryArea.setCaretPosition(0);
    }

    // ══════════════════════════════════════════════════════════════════
    //  CUSTOM CELL RENDERER — colors grade column
    // ══════════════════════════════════════════════════════════════════
    private class GradeColorRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(
                JTable table, Object value, boolean isSelected,
                boolean hasFocus, int row, int column) {

            super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            setHorizontalAlignment(CENTER);
            setFont(new Font("Segoe UI", Font.BOLD, 13));

            if (!isSelected) {
                String grade = value == null ? "" : value.toString();
                switch (grade) {
                    case "A+" -> setForeground(GOLD);
                    case "A"  -> setForeground(GREEN);
                    case "B"  -> setForeground(ACCENT);
                    case "C"  -> setForeground(new Color(253, 186, 116));
                    case "D"  -> setForeground(new Color(251, 146, 60));
                    default   -> setForeground(RED);
                }
                setBackground(BG_CARD);
            }
            return this;
        }
    }

    // ══════════════════════════════════════════════════════════════════
    //  UTILITIES
    // ══════════════════════════════════════════════════════════════════
    private void showInfo(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Info", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }

    // ══════════════════════════════════════════════════════════════════
    //  MAIN
    // ══════════════════════════════════════════════════════════════════
    public static void main(String[] args) {
        // Dark-friendly look
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        // Make default dialog/option panes match theme
        UIManager.put("OptionPane.background",        BG_PANEL);
        UIManager.put("Panel.background",             BG_PANEL);
        UIManager.put("OptionPane.messageForeground", TEXT_MAIN);

        SwingUtilities.invokeLater(() -> {
            StudentGradeTracker app = new StudentGradeTracker();
            app.setVisible(true);
        });
    }
}
