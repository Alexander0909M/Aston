package Lesson_7;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

class TriangleTest {
    private Triangle triangle;

    @BeforeEach
    void setUp() {
        triangle = new Triangle();
    }

    @Test
    void testPositiveValues() {
        Assertions.assertEquals(
                25.0,
                triangle.calculateArea(10, 5),
                0.0001
        );
    }

    @Test
    void testFractionalValues() {
        Assertions.assertEquals(
                6.0,
                triangle.calculateArea(4.8, 2.5),
                0.0001
        );
    }

    @Test
    void testZeroBase() {
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> triangle.calculateArea(0, 5)
        );
    }

    @Test
    void testZeroHeight() {
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> triangle.calculateArea(10, 0)
        );
    }

    @Test
    void testNegativeBase() {
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> triangle.calculateArea(-10, 5)
        );
    }

    @Test
    void testNegativeHeight() {
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> triangle.calculateArea(10, -5)
        );
    }
}