package task_n2;

import java.sql.*;
import java.util.Scanner;

public class PostgreSQL2 {
    protected static String postgreSQLURL = "jdbc:postgresql://localhost:5432/postgres";
    protected static Connection con;


    public static void createTable1() {
        try {
            Scanner scanner = new Scanner(System.in);
            con = DriverManager.getConnection(postgreSQLURL, "CHIFendse", "CHIFendse");
            System.out.println("--- СОЗДАНИЕ НОВОЙ ТАБЛИЦЫ ---");
            System.out.print("Введите имя таблицы: ");
            String tableName = scanner.nextLine();
            Statement stmt = con.createStatement();
            String tab = "CREATE TABLE IF NOT EXISTS " + tableName + " (Matrix1 VARCHAR(1000000), Matrix2 VARCHAR(1000000), Result VARCHAR(1000000))";
            stmt.executeUpdate(tab);
            System.out.println("Таблица '" + tableName + "' успешно создана!");
            stmt.close();
            con.close();


        } catch (SQLException e) {
            System.out.println("Такое имя не подходит!");
        }
    }
    public static void DataWriteDown(String data1, String data2) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите имя таблицы для записи: ");
        Object table = scanner.nextLine();

        try {
            con = DriverManager.getConnection(postgreSQLURL, "CHIFendse", "CHIFendse");
            String tab1 = "INSERT INTO " + table + " (matrix1, matrix2) VALUES (?, ?)";
            PreparedStatement stmt1 = con.prepareStatement(tab1);
            stmt1.setString(1, data1);
            stmt1.setString(2, data2);
            stmt1.executeUpdate();
            System.out.println("Успешная запись!");
            stmt1.close();
            con.close();
        } catch (Exception e) {
            System.out.println("Такой таблицы не существует! Попробуйте еще раз:");
            DataWriteDown(data1,data2);
        }
    }
    public static void updateData(String data1, String data2, String data3) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите имя таблицы для записи: ");
        Object table = scanner.nextLine();
        try {
            con = DriverManager.getConnection(postgreSQLURL, "CHIFendse", "CHIFendse");
            PreparedStatement stmt1 = con.prepareStatement("UPDATE " + table + " SET Result = ? WHERE matrix1 = ? AND matrix2 = ?");
            stmt1.setString(1, data3);
            stmt1.setString(2, data1);
            stmt1.setString(3, data2);
            stmt1.executeUpdate();
            System.out.println("Успешная запись!");
            stmt1.close();
            con.close();
        } catch (Exception e) {
            System.out.println("Такой таблицы не существует! Попробуйте еще раз:");
            updateData(data1,data2,data3);
        }
    }
}
