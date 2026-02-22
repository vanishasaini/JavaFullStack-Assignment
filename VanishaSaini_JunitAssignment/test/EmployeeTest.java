import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

class EmployeeTest {

    private EmployeeService service = new EmployeeService();

    @Test
    void testHighSalaryFilter() {

        List<Employee> employees = Arrays.asList(
                new Employee("Ritesh", 60000),
                new Employee("Aman", 40000),
                new Employee("John", 70000)
        );

        List<String> result =
                service.getHighSalaryEmployeeNames(employees);

        assertEquals(2, result.size());
        assertTrue(result.contains("Ritesh"));
        assertTrue(result.contains("John"));
    }

    @Test
    void testLowSalaryExcluded() {

        List<Employee> employees = Arrays.asList(
                new Employee("A", 30000),
                new Employee("B", 50000)
        );

        List<String> result =
                service.getHighSalaryEmployeeNames(employees);

        assertTrue(result.isEmpty());
    }

    @Test
    void testEmptyList() {

        List<String> result =
                service.getHighSalaryEmployeeNames(Collections.emptyList());

        assertTrue(result.isEmpty());
    }

    @Test
    void testAllMeetCondition() {

        List<Employee> employees = Arrays.asList(
                new Employee("A", 80000),
                new Employee("B", 90000)
        );

        List<String> result =
                service.getHighSalaryEmployeeNames(employees);

        assertEquals(2, result.size());
    }
}

