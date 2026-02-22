import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

class ProductServiceTest {

    private ProductService service = new ProductService();

    // 1. 10% discount test
    @Test
    void testTenPercentDiscount() {

        Product p = new Product("Laptop", 1000);

        Function<Product, Double> discount =
                product -> product.getPrice() * 0.9;

        double result = service.applyDiscount(p, discount);

        assertEquals(900, result);
    }

    // 2. 0% discount
    @Test
    void testZeroPercentDiscount() {

        Product p = new Product("Phone", 500);

        Function<Product, Double> discount =
                product -> product.getPrice();

        double result = service.applyDiscount(p, discount);

        assertEquals(500, result);
    }

    // 3. Negative price exception
    @Test
    void testNegativePrice() {
        assertThrows(IllegalArgumentException.class,
                () -> new Product("TV", -100));
    }

    // 4. Multiple products discount using Stream
    @Test
    void testMultipleProductsDiscount() {

        List<Product> products = Arrays.asList(
                new Product("A", 100),
                new Product("B", 200)
        );

        Function<Product, Double> discount =
                product -> product.getPrice() * 0.8;

        List<Double> result =
                service.applyDiscountToAll(products, discount);

        assertEquals(80, result.get(0));
        assertEquals(160, result.get(1));
    }

    // 5. Dynamic discount change
    @Test
    void testDynamicDiscountChange() {

        Product p = new Product("Item", 100);

        Function<Product, Double> tenPercent =
                product -> product.getPrice() * 0.9;

        Function<Product, Double> twentyPercent =
                product -> product.getPrice() * 0.8;

        assertEquals(90, service.applyDiscount(p, tenPercent));
        assertEquals(80, service.applyDiscount(p, twentyPercent));
    }
}