package Lesson_7;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

class NumberComparatorTest {
    private NumberComparator comparator;

    @BeforeEach
    void setUp() {
        comparator = new NumberComparator();
    }

    @Test
    void testFirstNumberGreater() {
        Assertions.assertEquals(
                "Первое число больше",
                comparator.compare(10, 5)
        );
    }

    @Test
    void testSecondNumberGreater() {
        Assertions.assertEquals(
                "Второе число больше",
                comparator.compare(5, 10)
        );
    }

    @Test
    void testEqualNumbers() {
        Assertions.assertEquals(
                "Числа равны",
                comparator.compare(5, 5)
        );
    }

    @Test
    void testNegativeNumbers() {
        Assertions.assertEquals(
                "Первое число больше",
                comparator.compare(-5, -10)
        );
    }

    @Test
    void testZeroAndNegativeNumber() {
        Assertions.assertEquals(
                "Первое число больше",
                comparator.compare(0, -5)
        );
    }
}