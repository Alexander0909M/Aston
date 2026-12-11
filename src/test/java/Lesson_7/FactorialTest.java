package Lesson_7;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class FactorialTest {
    private Factorial factorial;

    @BeforeEach
    void setUp() {
        factorial = new Factorial();
    }

    @Test
    void testFactorialPositiveNumber() {
        Assertions.assertEquals(120L, factorial.calculate(5));
    }

    @Test
    void testFactorialZero() {
        Assertions.assertEquals(1L, factorial.calculate(0));
    }

    @Test
    void testFactorialOne() {
        Assertions.assertEquals(1L, factorial.calculate(1));
    }

    @Test
    void testFactorialNegativeNumber() {
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> factorial.calculate(-1)
        );
    }

    @Test
    void testFactorialMaxNumber() {
        Assertions.assertEquals(
                2432902008176640000L,
                factorial.calculate(20)
        );
    }

    @Test
    void testFactorialOverflow() {
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> factorial.calculate(21)
        );
    }
}