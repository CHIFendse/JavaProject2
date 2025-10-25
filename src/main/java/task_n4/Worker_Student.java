package task_n4;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Worker_Student {
    public static void setWorker() {
        List<Worker> workers = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int count = 0;
        try {
            System.out.print("Введите сколько студентов вы хотите создать: ");
            count = sc.nextInt();
            if (count <= 0) {
                System.out.println("Ваше число слишком мало! Попробуйте еще:");
                setWorker();
            }
        } catch (Exception e) {
            System.out.println("Вы ввели не число, либо число слишком велико! Попробуйте еще:");
            setWorker();
        }
        for (int i = 1; i < (count + 1); i++) {
            System.out.println("Ввод данных для студента " + i + ":");

            try {
                Worker worker = new Worker();
                workers.add(worker);
                PostgreSQL4.DataWriteDown(workers.get(0).getName(), workers.get(0).getAge(), workers.get(0).getSalary());
                System.out.println("Студент успешно добавлен!");
            } catch (Exception e) {
                System.out.println("Ошибка при создании студента: " + e.getMessage());
                System.out.println("Попробуйте ввести данные заново.");
                i--;
            }
        }
    }
}
