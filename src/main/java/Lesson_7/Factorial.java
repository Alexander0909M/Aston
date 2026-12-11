package Lesson_7;

public class Factorial {

    public long calculate(int n) {
        if (n < 0 || n > 20) {
            throw new IllegalArgumentException(
                    "Число должно быть от 0 до 20"
            );
        }
        long result = 1;

        for (int i = 2; i <= n; i++) {
            result *= i;
        }

        return result;
    }
}