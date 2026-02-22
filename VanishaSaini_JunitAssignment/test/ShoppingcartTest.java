import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ShoppingcartTest {

    private ShoppingCart cart;

    @BeforeEach
    void setUp() {
        cart = new ShoppingCart();
    }

    // 1. Adding items increases total price
    @Test
    void testAddItem() {
        cart.addItem("Laptop", 50000);
        cart.addItem("Mouse", 500);

        assertEquals(50500, cart.getTotalPrice());
    }

    // 2. Removing item decreases total price
    @Test
    void testRemoveItem() {
        cart.addItem("Laptop", 50000);
        cart.addItem("Mouse", 500);

        cart.removeItem("Mouse");

        assertEquals(50000, cart.getTotalPrice());
    }

    // 3. Removing non-existent item throws exception
    @Test
    void testRemoveNonExistentItem() {
        assertThrows(IllegalArgumentException.class, () -> {
            cart.removeItem("Keyboard");
        });
    }

    // 4. Multiple items handled correctly
    @Test
    void testMultipleItems() {
        cart.addItem("Book", 300);
        cart.addItem("Pen", 50);
        cart.addItem("Bag", 1500);

        assertEquals(1850, cart.getTotalPrice());
    }

    // 5. Empty cart returns 0
    @Test
    void testEmptyCart() {
        assertEquals(0, cart.getTotalPrice());
    }
}

