import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

class OrderServiceTest {

    private OrderService service = new OrderService();

    // 1. Total price calculated correctly
    @Test
    void testCalculateTotal() {

        List<Order> orders = Arrays.asList(
                new Order(1, 100),
                new Order(2, 200),
                new Order(3, 300)
        );

        assertEquals(600, service.calculateTotal(orders));
    }

    // 2. Filter above threshold
    @Test
    void testFilterAboveThreshold() {

        List<Order> orders = Arrays.asList(
                new Order(1, 100),
                new Order(2, 500),
                new Order(3, 700)
        );

        List<Order> result =
                service.filterAboveThreshold(orders, 400);

        assertEquals(2, result.size());
    }

    // 3. No orders exist
    @Test
    void testEmptyOrders() {

        assertEquals(0,
                service.calculateTotal(Collections.emptyList()));
    }

    // 4. Multiple orders aggregated correctly
    @Test
    void testMultipleOrdersAggregation() {

        List<Order> orders = Arrays.asList(
                new Order(1, 50),
                new Order(2, 150)
        );

        assertEquals(200, service.calculateTotal(orders));
    }

    // 5. Negative order value throws exception
    @Test
    void testNegativeOrderValue() {

        assertThrows(IllegalArgumentException.class, () -> {
            new Order(10, -100);
        });
    }
}