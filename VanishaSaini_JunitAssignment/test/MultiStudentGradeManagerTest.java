

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MultiStudentGradeManagerTest {

    private MultiStudentGradeManager manager;

    @BeforeEach
    void setup() {
        manager = new MultiStudentGradeManager();
    }

    @Test
    void testMultipleStudents() {
        manager.addStudent("Ritesh");
        manager.addStudent("Aman");

        manager.addMarks("Ritesh", 80);
        manager.addMarks("Aman", 60);

        assertEquals(80, manager.calculateAverage("Ritesh"));
        assertEquals(60, manager.calculateAverage("Aman"));
    }

    @Test
    void testTopper() {
        manager.addStudent("A");
        manager.addStudent("B");

        manager.addMarks("A", 70);
        manager.addMarks("B", 90);

        assertEquals("B", manager.getTopper());
    }
}