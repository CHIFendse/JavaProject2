package task_n2;

import Base.Excel;
import task_n3.ShowPostgres;
import task_n4.ExcelDataWrite;

import java.util.Scanner;

public class Task_n2 {
    public static void start(){
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("1. Вывести все таблицы из PostgreSQL.");
            System.out.println("2. Создать таблицу в PostgreSQL.");
            System.out.println("3. Ввести две матрицы с клавиатуры.");
            System.out.println("4. Перемножить матрицы.");
            System.out.println("5. Сохранить все данные в Excel.");

            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                   ShowPostgres.showAllTables();
                    start();
                    break;
                case 2:
                    PostgreSQL2.createTable1();
                    start();
                    break;
                case 3:
                    ArrayPI.filling();
                    start();
                    break;
                case 4:
                    Matrix.multiplication();
                    start();
                    break;
                case 5:
                    task_n2.ExcelDataWrite.Ex();
                    start();
                    break;
                default:
                    System.out.println("Эта цифра не подходит!");
                    start();
            }
        } catch (Exception e) {
            System.out.println("Введите одну из предложенных цифр!");
            start();
        }
    }
}
