package Lesson_2_5;

// Исключение неправильного размера массива
class MyArraySizeException extends Exception {

    public MyArraySizeException(String message) {
        super(message);
    }
}

// Исключение некорректных данных массива
class MyArrayDataException extends Exception {

    public MyArrayDataException(int row, int column, String value) {
        super("Некорректные данные в ячейке [" + row + "][" +
                column + "]: " + value);
    }
}

// Основной класс
public class Main {

    public static void main(String[] args) {

        // Тест 1. Корректный массив 4x4
        String[][] correctArray = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };

        // Тест 2. Массив неправильного размера
        String[][] wrongSizeArray = {
                {"1", "2", "3"},
                {"4", "5", "6"},
                {"7", "8", "9"}
        };

        // Тест 3. Массив с некорректными данными
        String[][] wrongDataArray = {
                {"1", "2", "3", "4"},
                {"5", "6", "Java", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };

        System.out.println("===== Тест 1. Корректный массив =====");
        testArray(correctArray);

        System.out.println("\n===== Тест 2. Неправильный размер =====");
        testArray(wrongSizeArray);

        System.out.println("\n===== Тест 3. Некорректные данные =====");
        testArray(wrongDataArray);

        System.out.println("\n===== Тест 4. Выход за границы массива =====");

        // Генерация и обработка ArrayIndexOutOfBoundsException
        int[] array = {10, 20, 30};

        try {
            System.out.println(array[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException: " +
                    "Выход за границы массива!");
            System.out.println("Детали ошибки: " + e.getMessage());
        }
    }

    // Проверка размера массива и подсчет суммы
    public static int sumArray(String[][] array)
            throws MyArraySizeException, MyArrayDataException {

        // Проверяем количество строк
        if (array == null || array.length != 4) {
            throw new MyArraySizeException(
                    "Массив должен иметь размер 4x4!"
            );
        }

        // Проверяем количество столбцов в каждой строке
        for (int i = 0; i < array.length; i++) {
            if (array[i] == null || array[i].length != 4) {
                throw new MyArraySizeException(
                        "Неправильный размер строки " + i +
                                ". Массив должен иметь размер 4x4!"
                );
            }
        }

        int sum = 0;

        // Преобразуем элементы в int и суммируем
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {

                try {
                    sum += Integer.parseInt(array[i][j]);
                } catch (NumberFormatException e) {
                    throw new MyArrayDataException(
                            i, j, array[i][j]
                    );
                }
            }
        }

        return sum;
    }

    // Вызов метода и обработка исключений
    public static void testArray(String[][] array) {

        try {
            int result = sumArray(array);
            System.out.println("Сумма элементов массива: " + result);

        } catch (MyArraySizeException e) {
            System.out.println("MyArraySizeException: " +
                    e.getMessage());

        } catch (MyArrayDataException e) {
            System.out.println("MyArrayDataException: " +
                    e.getMessage());
        }
    }
}
