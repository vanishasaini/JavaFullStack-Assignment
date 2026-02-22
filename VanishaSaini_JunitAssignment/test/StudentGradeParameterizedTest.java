

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class StudentGradeParameterizedTest {

    @ParameterizedTest
    @ValueSource(ints = {10, 40, 75})
    void testValidMarks(int mark) {
        StudentGradeCalculator s = new StudentGradeCalculator();
        assertDoesNotThrow(() -> s.addMarks(mark));
    }

    @ParameterizedTest
    @ValueSource(ints = {-1, -10})
    void testInvalidMarks(int mark) {
        StudentGradeCalculator s = new StudentGradeCalculator();
        assertThrows(IllegalArgumentException.class, () -> s.addMarks(mark));
    }
}