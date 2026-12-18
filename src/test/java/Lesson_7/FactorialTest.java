package Lesson_7;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FactorialTest {

    private Factorial factorial;

    @BeforeMethod
    public void setUp() {
        factorial = new Factorial();
    }

    @Test
    public void testFactorialOfZero() {
        Assert.assertEquals(factorial.calculate(0), 1L);
    }

    @Test
    public void testFactorialOfOne() {
        Assert.assertEquals(factorial.calculate(1), 1L);
    }

    @Test
    public void testFactorialOfFive() {
        Assert.assertEquals(factorial.calculate(5), 120L);
    }

    @Test
    public void testFactorialOfTwenty() {
        Assert.assertEquals(
                factorial.calculate(20),
                2432902008176640000L
        );
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testNegativeNumber() {
        factorial.calculate(-1);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testNumberGreaterThanTwenty() {
        factorial.calculate(21);
    }
}