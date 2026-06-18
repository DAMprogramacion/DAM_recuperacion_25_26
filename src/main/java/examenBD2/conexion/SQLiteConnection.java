package examenBD2.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SQLiteConnection {
    private static Connection connection;
    private static final String URL = "jdbc:sqlite:baseDatos/Products_DB.db";

    private SQLiteConnection(){
        try {
            connection = DriverManager.getConnection(URL);
            System.out.println("Conectado a la BD....");
        } catch (SQLException e) {
            System.err.println(e);
        }
    }
    public static Connection getInstance(){
        try {
            if (connection == null || connection.isClosed()){
                new SQLiteConnection();
            }
        } catch (SQLException e) {
            System.err.println(e);
        }
        return connection;
    }

    public static void main(String[] args) {
        Connection c1 = SQLiteConnection.getInstance();
        Connection c2 = SQLiteConnection.getInstance();
        System.out.println(c1 == c2);
    }
}
