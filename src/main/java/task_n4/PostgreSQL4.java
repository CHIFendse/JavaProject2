package task_n4;

import javax.xml.crypto.Data;
import java.sql.*;
import java.util.Scanner;

public class PostgreSQL4 {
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
            String tab = "CREATE TABLE IF NOT EXISTS " + tableName + " (Name VARCHAR(255), Age VARCHAR(255), Salary VARCHAR(255))";
            stmt.executeUpdate(tab);
            System.out.println("Таблица '" + tableName + "' успешно создана!");
            stmt.close();
            con.close();


        } catch (SQLException e) {
            System.out.println("Такое имя не подходит!");
        }
    }

    public static void DataWriteDown(String data1, int data2, double data3) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите имя таблицы для записи: ");
        Object table = scanner.nextLine();

        try {
            con = DriverManager.getConnection(postgreSQLURL, "CHIFendse", "CHIFendse");
            String tab1 = "INSERT INTO " + table + " (Name, Age, Salary) VALUES (?, ?, ?)";
            PreparedStatement stmt1 = con.prepareStatement(tab1);
            stmt1.setString(1, data1);
            stmt1.setInt(2, data2);
            stmt1.setDouble(3, data3);
            stmt1.executeUpdate();
            System.out.println("Успешная запись!");
            stmt1.close();
            con.close();
        } catch (SQLException e) {
            System.out.println("Такой таблицы не существует! Попробуйте еще раз:");
            DataWriteDown(data1,data2,data3);
        }
    }
}