package Lesson_7;

public class Triangle {

    public double calculateArea(double base, double height) {
        if (!Double.isFinite(base)
                || !Double.isFinite(height)
                || base <= 0 || height <= 0) {
            throw new IllegalArgumentException(
                    "Основание и высота должны быть положительными конечными числами"
            );
        }
        return base * height / 2;
    }
}