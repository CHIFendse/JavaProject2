package task_n3;

import java.sql.*;
import java.util.Scanner;

public class PostgreSQL3 {
    protected static String postgreSQLURL = "jdbc:postgresql://localhost:5432/postgres";
    protected static Connection con;

    public static void createTable1() {
        Scanner scanner = new Scanner(System.in);
        try {
            con = DriverManager.getConnection(postgreSQLURL, "CHIFendse", "CHIFendse");
            System.out.println("--- СОЗДАНИЕ НОВОЙ ТАБЛИЦЫ ---");
            System.out.print("Введите имя таблицы: ");
            String tableName = scanner.nextLine();
            Statement stmt = con.createStatement();
            String tab = "CREATE TABLE IF NOT EXISTS " + tableName + " (arr VARCHAR(255), arr1 VARCHAR(255), arr2 VARCHAR(255))";
            stmt.executeUpdate(tab);
            System.out.println("Таблица '" + tableName + "' успешно создана!");
            stmt.close();
            con.close();


        } catch (Exception e) {
            System.out.println("Такое имя не подходит! Попробуйте еще:");
            createTable1();
        }
    }
    public static void DataWriteDown(String data1) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите имя таблицы для записи: ");
        Object table = scanner.nextLine();

        try {
            con = DriverManager.getConnection(postgreSQLURL, "CHIFendse", "CHIFendse");
            String tab1 = "INSERT INTO " + table + " (arr) VALUES (?)";
            PreparedStatement stmt1 = con.prepareStatement(tab1);
            stmt1.setString(1, data1);
            stmt1.executeUpdate();
            System.out.println("Успешная запись!");
            stmt1.close();
            con.close();
        } catch (Exception e) {
            System.out.println("Такой таблицы не существует! Попробуйте еще раз:");
            DataWriteDown(data1);
        }
    }
    public static void updateData(String data1, String data2, String data3) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите имя таблицы для записи: ");
        Object table = scanner.nextLine();
        try {
            con = DriverManager.getConnection(postgreSQLURL, "CHIFendse", "CHIFendse");
            PreparedStatement stmt1 = con.prepareStatement("UPDATE " + table + " SET arr1 = ?, arr2 = ? WHERE arr = ?");
            stmt1.setString(1, data2);
            stmt1.setString(2, data3);
            stmt1.setString(3, data1);
            stmt1.executeUpdate();
            stmt1.close();
            System.out.println("Успешная запись!");
            con.close();
        } catch (Exception e) {
            System.out.println("Такой таблицы не существует! Попробуйте еще раз:");
            updateData(data1,data2,data3);
        }
    }
}
