package task_n2;

import Base.Excel;

import java.util.Scanner;

public class ExcelDataWrite {
    public static void Ex() {
        Scanner sc1 = new Scanner(System.in);
        System.out.println("Введите название таблицы:");
        String table = sc1.nextLine();
        try {
            Excel.ExportToExcel(table);
        } catch (Exception e) {
            System.out.println("Ошибка записи, что-то не так.");
        };
    }
}
