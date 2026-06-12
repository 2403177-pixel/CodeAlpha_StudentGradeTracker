import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Represents a student with their name and subject grades.
 * Author: Pranav Jayawant Kadam | CodeAlpha Internship
 */
public class Student {

    private String name;
    // subject -> grade (0–100)
    private Map<String, Double> grades;

    public Student(String name) {
        this.name = name;
        this.grades = new LinkedHashMap<>();
    }

    public String getName() { return name; }

    public void addGrade(String subject, double grade) {
        grades.put(subject, grade);
    }

    public Map<String, Double> getGrades() { return grades; }

    /** Returns average across all subjects, or 0 if no grades. */
    public double getAverage() {
        if (grades.isEmpty()) return 0;
        double sum = 0;
        for (double g : grades.values()) sum += g;
        return sum / grades.size();
    }

    /** Highest grade among all subjects. */
    public double getHighest() {
        return grades.values().stream().mapToDouble(Double::doubleValue).max().orElse(0);
    }

    /** Lowest grade among all subjects. */
    public double getLowest() {
        return grades.values().stream().mapToDouble(Double::doubleValue).min().orElse(0);
    }

    /** Letter grade based on average. */
    public String getLetterGrade() {
        double avg = getAverage();
        if (avg >= 90) return "A+";
        if (avg >= 80) return "A";
        if (avg >= 70) return "B";
        if (avg >= 60) return "C";
        if (avg >= 50) return "D";
        return "F";
    }

    @Override
    public String toString() { return name; }
}
