package Lesson_7;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class NumberComparatorTest {

    private NumberComparator comparator;

    @BeforeMethod
    public void setUp() {
        comparator = new NumberComparator();
    }

    @Test
    public void testFirstNumberGreater() {
        Assert.assertEquals(
                comparator.compare(10, 5),
                "Первое число больше"
        );
    }

    @Test
    public void testSecondNumberGreater() {
        Assert.assertEquals(
                comparator.compare(5, 10),
                "Второе число больше"
        );
    }

    @Test
    public void testEqualNumbers() {
        Assert.assertEquals(
                comparator.compare(5, 5),
                "Числа равны"
        );
    }

    @Test
    public void testNegativeNumbers() {
        Assert.assertEquals(
                comparator.compare(-5, -10),
                "Первое число больше"
        );
    }

    @Test
    public void testZeroAndNegativeNumber() {
        Assert.assertEquals(
                comparator.compare(0, -5),
                "Первое число больше"
        );
    }
}