import java.util.*;
public class StudentGradeCalculator {
	private List<Integer> ms = new ArrayList<>();

    public void addMarks(int marks) {
        if (marks < 0) {
            throw new IllegalArgumentException("Marks cannot be negative");
        }
        ms.add(marks);
    }

    public double calculatorAverage() {
        if (ms.isEmpty()) {
            throw new IllegalArgumentException("No marks added");
        }

        int sum = 0;
        for (int mark : ms) {
            sum += mark;
        }

        return (double) sum / ms.size();
    }

    public String getResult() {
        double avg = calculatorAverage();
        return avg >= 40 ? "PASS" : "FAIL";

}
}
