import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class TemperatureConverterTest {

    private TemperatureConverter converter = new TemperatureConverter();

    // 1. Known Celsius to Fahrenheit values
    @Test
    void testCelsiusToFahrenheit() {
        assertEquals(32, converter.celsiusToFahrenheit(0), 0.001);
        assertEquals(212, converter.celsiusToFahrenheit(100), 0.001);
    }

    // 2. Known Fahrenheit to Celsius values
    @Test
    void testFahrenheitToCelsius() {
        assertEquals(0, converter.fahrenheitToCelsius(32), 0.001);
        assertEquals(100, converter.fahrenheitToCelsius(212), 0.001);
    }

    // 3. Negative Celsius values
    @Test
    void testNegativeCelsius() {
        assertEquals(-40, converter.celsiusToFahrenheit(-40), 0.001);
    }

    // 4. Large Fahrenheit values
    @Test
    void testLargeFahrenheit() {
        assertEquals(537.78, converter.fahrenheitToCelsius(1000), 0.01);
    }

    // 5. Verify 0°C = 32°F
    @Test
    void testZeroCelsiusEquals32Fahrenheit() {
        assertEquals(32, converter.celsiusToFahrenheit(0), 0.001);
    }
}