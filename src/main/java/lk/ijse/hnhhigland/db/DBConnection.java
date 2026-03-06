package lk.ijse.hnhhigland.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private final static String DB_URL = "jdbc:mysql://localhost:3306/HNH_Highland_System";
    private final static String USER = "root";
    private final static String PASSWORD = "mysql";

    private static Connection connection;
    private static DBConnection dbconnection;

    private DBConnection() throws SQLException {
        connection = DriverManager.getConnection (DB_URL, USER, PASSWORD);
    }

    public static DBConnection getInstance() throws SQLException {
        if (dbconnection == null) {
            dbconnection = new DBConnection();
        }
        return dbconnection;
    }

    public static Connection getConnection() {
        return connection;
    }
}
