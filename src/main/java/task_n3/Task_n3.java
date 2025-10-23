package task_n3;

import java.util.Scanner;

public class Task_n3 {

    public static void start () {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("1. Вывести все таблицы из базы данных PostgreSQL.");
            System.out.println("2. Создать таблицу в базе данных PostgreSQL.");
            System.out.println("3. Ввести одномерный массив.");
            System.out.println("4. Отсортировать массив.");
            System.out.println("5. Сохранить результаты в Excel.");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    ShowPostgres.showAllTables();
                    start();
                    break;
                case 2:
                    PostgreSQL3.createTable1();
                    start();
                    break;
                case 3:
                    ArrayPI.mas();
                    start();
                    break;
                case 4:
                    Sort.PuzirVoz();
                    Sort.PuzirYb();
                    start();
                    break;
                case 5:
                    task_n3.ExcelDataWrite.Ex();
                    start();
                    break;
                default:
                    System.out.println("Эта цифра не подходит!");
                    start();
            }
        }
        catch (Exception e) {
            System.out.println("Введите одну из предложенных цифр!"+e);
            start();
        }
    }
}
