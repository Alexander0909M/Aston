package Lesson_2_6;

import java.util.*;

// Задание 1. Класс Student
class Student {

    private final String name;
    private final String group;
    private int course;
    private final Map<String, Integer> grades;

    // Конструктор
    public Student(String name, String group, int course,
                   Map<String, Integer> grades) {
        this.name = name;
        this.group = group;
        this.course = course;
        this.grades = new HashMap<>(grades);
    }

    public String getName() {
        return name;
    }

    public String getGroup() {
        return group;
    }

    public int getCourse() {
        return course;
    }

    // Расчет среднего балла
    public double getAverageGrade() {

        if (grades.isEmpty()) {
            return 0;
        }

        int sum = 0;

        for (int grade : grades.values()) {
            sum += grade;
        }

        return (double) sum / grades.size();
    }

    // Перевод на следующий курс
    public void nextCourse() {
        if (getAverageGrade() >= 3) {
            course++;
        }
    }

    // Вывод информации о студенте
    public void printInfo() {
        System.out.printf(
                "%s, группа: %s, курс: %d, средний балл: %.2f%n",
                name, group, course, getAverageGrade()
        );
    }
}

// Задание 2. Телефонный справочник
class PhoneBook {

    private final Map<String, List<String>> contacts =
            new HashMap<>();

    // Добавление фамилии и номера телефона
    public void add(String surname, String phoneNumber) {

        contacts.computeIfAbsent(
                surname, key -> new ArrayList<>()
        ).add(phoneNumber);
    }

    // Поиск всех телефонов по фамилии
    public List<String> get(String surname) {

        return new ArrayList<>(
                contacts.getOrDefault(
                        surname, Collections.emptyList()
                )
        );
    }
}

// Основной класс
public class Main {

    public static void main(String[] args) {

        System.out.println("===== ЗАДАНИЕ 1. СТУДЕНТЫ =====");

        // Создаем коллекцию студентов
        Set<Student> students = new LinkedHashSet<>();

        students.add(new Student(
                "Иванов Иван", "101", 1,
                Map.of(
                        "Математика", 5,
                        "Информатика", 4,
                        "Физика", 5
                )
        ));

        students.add(new Student(
                "Петров Петр", "101", 1,
                Map.of(
                        "Математика", 2,
                        "Информатика", 2,
                        "Физика", 3
                )
        ));

        students.add(new Student(
                "Сидорова Анна", "201", 2,
                Map.of(
                        "Математика", 4,
                        "Информатика", 5,
                        "Физика", 4
                )
        ));

        students.add(new Student(
                "Смирнов Алексей", "201", 2,
                Map.of(
                        "Математика", 3,
                        "Информатика", 3,
                        "Физика", 3
                )
        ));

        students.add(new Student(
                "Кузнецова Мария", "301", 3,
                Map.of(
                        "Математика", 2,
                        "Информатика", 2,
                        "Физика", 2
                )
        ));

        // Вывод исходного списка студентов
        System.out.println("\nИсходный список студентов:");

        for (Student student : students) {
            student.printInfo();
        }

        // Удаляем студентов со средним баллом меньше 3
        removeStudents(students);

        System.out.println("\nПосле отчисления студентов:");

        for (Student student : students) {
            student.printInfo();
        }

        // Переводим студентов на следующий курс
        transferStudents(students);

        System.out.println("\nПосле перевода на следующий курс:");

        for (Student student : students) {
            student.printInfo();
        }

        // Вывод студентов определенного курса
        printStudents(students, 2);
        printStudents(students, 3);
        printStudents(students, 4);

        System.out.println("\n===== ЗАДАНИЕ 2. ТЕЛЕФОННЫЙ СПРАВОЧНИК =====");

        PhoneBook phoneBook = new PhoneBook();

        // Добавляем записи
        phoneBook.add("Иванов", "+7 900 111-11-11");
        phoneBook.add("Петров", "+7 900 222-22-22");
        phoneBook.add("Иванов", "+7 900 333-33-33");
        phoneBook.add("Сидоров", "+7 900 444-44-44");
        phoneBook.add("Иванов", "+7 900 555-55-55");

        // Поиск телефонов по фамилии
        printPhones(phoneBook, "Иванов");
        printPhones(phoneBook, "Петров");
        printPhones(phoneBook, "Сидоров");
        printPhones(phoneBook, "Кузнецов");
    }

    // Удаление студентов со средним баллом меньше 3
    public static void removeStudents(Set<Student> students) {

        students.removeIf(
                student -> student.getAverageGrade() < 3
        );
    }

    // Перевод студентов на следующий курс
    public static void transferStudents(Set<Student> students) {

        for (Student student : students) {
            student.nextCourse();
        }
    }

    // Вывод имен студентов указанного курса
    public static void printStudents(Set<Student> students,
                                     int course) {

        System.out.println("\nСтуденты " + course + " курса:");

        boolean found = false;

        for (Student student : students) {

            if (student.getCourse() == course) {
                System.out.println(student.getName());
                found = true;
            }
        }

        if (!found) {
            System.out.println("Студенты не найдены");
        }
    }

    // Вывод всех телефонов по фамилии
    public static void printPhones(PhoneBook phoneBook,
                                   String surname) {

        List<String> phones = phoneBook.get(surname);

        System.out.println("\nФамилия: " + surname);

        if (phones.isEmpty()) {
            System.out.println("Телефонные номера не найдены");
        } else {
            for (String phone : phones) {
                System.out.println(phone);
            }
        }
    }
}
