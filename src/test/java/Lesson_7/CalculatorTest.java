package Lesson_7;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

class CalculatorTest {
    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    void testAddition() {
        Assertions.assertEquals(15, calculator.add(10, 5));
    }

    @Test
    void testAdditionWithNegativeNumber() {
        Assertions.assertEquals(5, calculator.add(10, -5));
    }

    @Test
    void testSubtraction() {
        Assertions.assertEquals(5, calculator.subtract(10, 5));
    }

    @Test
    void testSubtractionWithNegativeResult() {
        Assertions.assertEquals(-5, calculator.subtract(5, 10));
    }

    @Test
    void testMultiplication() {
        Assertions.assertEquals(50, calculator.multiply(10, 5));
    }

    @Test
    void testMultiplicationByZero() {
        Assertions.assertEquals(0, calculator.multiply(10, 0));
    }

    @Test
    void testDivision() {
        Assertions.assertEquals(
                2.5,
                calculator.divide(5, 2),
                0.0001
        );
    }

    @Test
    void testDivisionByZero() {
        Assertions.assertThrows(
                ArithmeticException.class,
                () -> calculator.divide(10, 0)
        );
    }
}