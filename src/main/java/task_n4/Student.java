package task_n4;

import java.util.Scanner;

public abstract class Student {
    private static String name;
    private static int age;

    public Student() {
        this.name=setName();
        this.age=setAge();
    }

    public static String getName() {
        return name;
    }

    public static String setName() {
        String name = "";
        Scanner scanner =new Scanner(System.in);
        try {
            System.out.print("Введите имя студента: ");
            name = scanner.nextLine().trim();

            if (name.isEmpty()) {
                throw new IllegalArgumentException("Имя не может быть пустым!");
            }
            if (!name.matches("[a-zA-Zа-яА-Я\\s-]+")) {
                throw new IllegalArgumentException("Имя может содержать только буквы, пробелы и дефисы!");
            }
            if (name.length() < 2) {
                throw new IllegalArgumentException("Имя должно содержать минимум 2 символа!");
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage()+" Попробуйте еще раз:");
            setName();
        }
        return name;
    }

    public static int getAge() {
        return age;
    }

    public static int setAge() {
        Scanner scanner =new Scanner(System.in);
        int age = 0;
        try {
            System.out.print("Введите возраст студента (16-65): ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                throw new IllegalArgumentException("Возраст не может быть пустым!");
            }

            age = Integer.parseInt(input);

            if (age < 16 || age > 65) {
                throw new IllegalArgumentException("Возраст должен быть от 16 до 65 лет!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Вы ввели не число! Попробуйте еще раз:");
            setAge();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage()+" Попробуйте еще раз:");
            setAge();
        }catch (Exception e) {
            System.out.println("Вы ввели не число! Попробуйте еще раз:");
            setAge();
        }
        return age;
    }
}
