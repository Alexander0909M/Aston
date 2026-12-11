package Lesson_7;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CalculatorTest {

    private Calculator calculator;

    @BeforeMethod
    public void setUp() {
        calculator = new Calculator();
    }

    @Test
    public void testAddition() {
        Assert.assertEquals(calculator.add(10, 5), 15);
    }

    @Test
    public void testAdditionWithNegativeNumber() {
        Assert.assertEquals(calculator.add(10, -5), 5);
    }

    @Test
    public void testSubtraction() {
        Assert.assertEquals(calculator.subtract(10, 5), 5);
    }

    @Test
    public void testSubtractionWithNegativeResult() {
        Assert.assertEquals(calculator.subtract(5, 10), -5);
    }

    @Test
    public void testMultiplication() {
        Assert.assertEquals(calculator.multiply(10, 5), 50);
    }

    @Test
    public void testMultiplicationByZero() {
        Assert.assertEquals(calculator.multiply(10, 0), 0);
    }

    @Test
    public void testDivision() {
        Assert.assertEquals(
                calculator.divide(5, 2),
                2.5,
                0.0001
        );
    }

    @Test(expectedExceptions = ArithmeticException.class)
    public void testDivisionByZero() {
        calculator.divide(10, 0);
    }
}