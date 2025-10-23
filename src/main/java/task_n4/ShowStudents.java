package task_n4;

import java.sql.*;
import java.util.Scanner;

public class ShowStudents {
    protected static String postgreSQLURL = "jdbc:postgresql://localhost:5432/postgres";
    protected static Connection con;
    public static void Info_all_student() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите имя таблицы для вывода информации: ");
        Object table = scanner.nextLine();

        try {
            con = DriverManager.getConnection(postgreSQLURL, "CHIFendse", "CHIFendse");
            String sql = "SELECT * FROM " + table;

            try (Statement stmt = con.createStatement();
                 ResultSet resultSet = stmt.executeQuery(sql)) {

                ResultSetMetaData metaData = resultSet.getMetaData();
                int columnCount = metaData.getColumnCount();

                for (int i = 1; i <= columnCount; i++) {
                    System.out.print(metaData.getColumnName(i) + "\t");
                }
                System.out.println();
                System.out.println("-".repeat(columnCount * 7));

                while (resultSet.next()) {
                    for (int i = 1; i <= columnCount; i++) {
                        System.out.print(resultSet.getString(i) + "\t");
                    }
                    System.out.println();
                }
                System.out.println();
            }
        } catch (SQLException e) {
            System.out.println("Такой таблицы не существует!");
            Info_all_student();
        }
    }
}
