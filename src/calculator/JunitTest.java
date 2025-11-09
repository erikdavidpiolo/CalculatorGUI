package calculator;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class JunitTest {
    private Calculator calc;

    @BeforeEach
    public void setUp() {
        calc = new Calculator();
    }

    @Test
    public void testAddition() {
        assertEquals(12.0, calc.add(5.0, 7.0), 0.0001);
    }

    @Test
    public void testSubtraction() {
        assertEquals(6.0, calc.subtract(10.0, 4.0));
        assertEquals(-1.5, calc.subtract(2.5, 4.0));
    }

    @Test
    public void testMultiplication() {
        assertEquals(7.0, calc.multiply(3.5, 2.0));
        assertEquals(-15.0, calc.multiply(3.0, -5.0));
    }

    @Test
    public void testDivision() {
        assertEquals(4.0, calc.divide(10.0, 2.5));
        assertThrows(ArithmeticException.class, () -> {
            calc.divide(5.0, 0.0);
        });
    }

    // --- Scientific Function Tests ---

    @Test
    public void testPower() {
        assertEquals(8.0, calc.power(2.0, 3.0));
        assertEquals(2.0, calc.power(4.0, 0.5));
    }

    @Test
    public void testReciprocal() {
        assertEquals(0.25, calc.reciprocal(4.0));
        assertThrows(ArithmeticException.class, () -> {
            calc.reciprocal(0.0);
        });
    }

    @Test
    public void testSquareRoot() {
        assertEquals(3.0, calc.sqrt(9.0));
    }

    @Test
    public void testLogarithm() {
        assertEquals(2.0, calc.log(Math.exp(2.0)));
    }

    @Test
    public void testFactorial() {
        assertEquals(120.0, calc.factorial(5));
        assertEquals(1.0, calc.factorial(0));
        assertThrows(IllegalArgumentException.class, () -> {
            calc.factorial(-1);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            calc.factorial(11);
        });
    }

    @Test
    public void testToggleSign() {
        assertEquals(-15.0, calc.toggleSign(15.0));
        assertEquals(20.0, calc.toggleSign(-20.0));
    }

}
