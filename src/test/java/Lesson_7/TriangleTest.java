package Lesson_7;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TriangleTest {

    private Triangle triangle;

    @BeforeMethod
    public void setUp() {
        triangle = new Triangle();
    }

    @Test
    public void testPositiveValues() {
        Assert.assertEquals(
                triangle.calculateArea(10, 5),
                25.0,
                0.0001
        );
    }

    @Test
    public void testFractionalValues() {
        Assert.assertEquals(
                triangle.calculateArea(4.8, 2.5),
                6.0,
                0.0001
        );
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testZeroBase() {
        triangle.calculateArea(0, 5);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testZeroHeight() {
        triangle.calculateArea(10, 0);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testNegativeBase() {
        triangle.calculateArea(-10, 5);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testNegativeHeight() {
        triangle.calculateArea(10, -5);
    }
}