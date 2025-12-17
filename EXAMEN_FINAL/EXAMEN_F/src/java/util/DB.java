package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB {

    private static final String URL =
            "jdbc:mysql://localhost:3306/planilla?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "Mgjc180420";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se encontró el driver MySQL (mysql-connector).", e);
        }
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
