import java.util.*;
public class MultiStudentGradeManager {
    // Store student name and their grade calculator
    private Map<String, StudentGradeCalculator> students = new HashMap<>();

    // Add new student
    public void addStudent(String name) {
        students.put(name, new StudentGradeCalculator());
    }

    // Add marks to a specific student
    public void addMarks(String name, int marks) {
        if (!students.containsKey(name)) {
            throw new IllegalArgumentException("Student not found");
        }

        students.get(name).addMarks(marks);
    }

    // Calculate average of a student
    public double calculateAverage(String name) {
        if (!students.containsKey(name)) {
            throw new IllegalArgumentException("Student not found");
        }

        return students.get(name).calculatorAverage();
    }

    // Get PASS/FAIL result of student
    public String getResult(String name) {
        if (!students.containsKey(name)) {
            throw new IllegalArgumentException("Student not found");
        }

        return students.get(name).getResult();
    }

    // Find topper student
    public String getTopper() {
        if (students.isEmpty()) {
            throw new IllegalArgumentException("No students added");
        }

        String topper = null;
        double highest = Double.MIN_VALUE;

        for (String name : students.keySet()) {
            double avg = students.get(name).calculatorAverage();

            if (avg > highest) {
                highest = avg;
                topper = name;
            }
        }

        return topper;
}
}
