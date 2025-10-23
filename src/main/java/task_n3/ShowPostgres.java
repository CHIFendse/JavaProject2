package task_n3;

import java.sql.*;
import java.util.Scanner;


public class ShowPostgres {
    final protected static Scanner scanner = new Scanner(System.in);
    protected static String postgreSQLURL = "jdbc:postgresql://localhost:5432/postgres";
    protected static Connection con;
    public static void showAllTables() {
        try {
            con = DriverManager.getConnection(postgreSQLURL, "CHIFendse", "CHIFendse");
            DatabaseMetaData metaData = con.getMetaData();
            ResultSet tables = metaData.getTables(null, null, "%", new String[]{"TABLE"});
            System.out.println("--- ТАБЛИЦЫ В БАЗЕ ДАННЫХ ---");
            boolean hasTables = false;

            while (tables.next()) {
                hasTables = true;
                String tableName = tables.getString("TABLE_NAME");

                System.out.println("Таблица: " + tableName);

            }

            if (!hasTables) {
                System.out.println("В базе данных нет таблиц.");
            }
            con.close();
        } catch (SQLException e) {
            System.out.println("Ошибка при получении списка таблиц: " + e.getMessage());
        }
    }
}
