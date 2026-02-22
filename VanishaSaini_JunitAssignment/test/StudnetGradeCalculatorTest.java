import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class StudnetGradeCalculatorTest {

	 @Test
	    void testAverage() {
	        StudentGradeCalculator s = new StudentGradeCalculator();
	        s.addMarks(50);
	        s.addMarks(70);

	        assertEquals(60, s.calculatorAverage());
	    }

	    @Test
	    void testPass() {
	        StudentGradeCalculator s = new StudentGradeCalculator();
	        s.addMarks(80);

	        assertEquals("PASS", s.getResult());
	    }

	    @Test
	    void testFail() {
	        StudentGradeCalculator s = new StudentGradeCalculator();
	        s.addMarks(30);

	        assertEquals("FAIL", s.getResult());

}
}
