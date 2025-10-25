package task_n4;

import java.util.Scanner;

public class Worker extends Student{
    private static double salary;

    public Worker(){
        this.salary = setSalary();
    }

    public static double getSalary() {
        return salary;
    }


    public static double setSalary(){
        double salary = 0;
        Scanner scanner =new Scanner(System.in);
        try {
            System.out.print("Введите зарплату студента: ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                throw new IllegalArgumentException("Зарплата не может быть пустой!");
            }

            salary = Double.parseDouble(input);

            if (salary < 0) {
                throw new IllegalArgumentException("Зарплата не может быть отрицательной!");
            }
            if (salary > 1000000) {
                throw new IllegalArgumentException("Зарплата не может превышать 1 000 000!");
            }
        } catch (Exception e) {
            System.out.println("Вы ввели не число! Попробуйте еще:");
            setSalary();
        }

        return salary;
    }

}
