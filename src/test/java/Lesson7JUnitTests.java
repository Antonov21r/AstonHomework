import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Lesson7JUnitTests {

    @Test
    void testFactorial() {
        assertEquals(120, FactorialCalculator.factorial(5));
        assertEquals(1, FactorialCalculator.factorial(0));
        assertThrows(IllegalArgumentException.class, () -> FactorialCalculator.factorial(-1));
    }

    @Test
    void testTriangleArea() {
        assertEquals(6.0, TriangleArea.area(3, 4, 5), 0.0001);
        assertThrows(IllegalArgumentException.class, () -> TriangleArea.area(1, 2, 3));
    }

    @Test
    void testArithmeticOperations() {
        assertEquals(5, ArithmeticOperations.add(2,3));
        assertEquals(1, ArithmeticOperations.subtract(3,2));
        assertEquals(6, ArithmeticOperations.multiply(2,3));
        assertEquals(2.0, ArithmeticOperations.divide(4,2));
        assertThrows(ArithmeticException.class, () -> ArithmeticOperations.divide(1,0));
    }

    @Test
    void testNumberComparison() {
        assertEquals(0, NumberComparison.compare(5,5));
        assertTrue(NumberComparison.compare(3,2) > 0);
        assertTrue(NumberComparison.compare(2,3) < 0);
    }
}
