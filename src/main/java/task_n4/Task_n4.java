package task_n4;
import task_n3.ShowPostgres;

import java.util.Scanner;

public class Task_n4 {
    public static void start(){
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("1. Вывести все таблицы из PostgreSQL.");
            System.out.println("2. Создать таблицу в PostgreSQL.");
            System.out.println("3. Ввод с клавиатуры значений ВСЕХ полей.");
            System.out.println("4. Вывод всех полей из БД.");
            System.out.println("5. Сохранить все данные в Excel.");

            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    ShowPostgres.showAllTables();
                    start();
                    break;
                case 2:
                    PostgreSQL4.createTable1();
                    start();
                    break;
                case 3:
                    Worker_Student.setWorker();
                    start();
                    break;
                case 4:
                    ShowStudents.Info_all_student();
                    start();
                    break;
                case 5:
                    task_n4.ExcelDataWrite.Ex();
                    start();
                    break;
                default:
                    System.out.println("Эта цифра не подходит! Попробуйте еще:");
                    start();
            }
        } catch (Exception e) {
            System.out.println("Введите одну из предложенных цифр!");
            start();
        }
    }
}
