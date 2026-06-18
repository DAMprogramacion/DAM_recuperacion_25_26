package examenBD2.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionSimple {
    private static Connection conexion;
    private static final String URL = "jdbc:sqlite:baseDatos/Products_DB.db";

    public static Connection getInstance() {
        try {
            if (conexion == null || conexion.isClosed()) {
                conexion = DriverManager.getConnection(URL);
            }
        } catch (SQLException e) {
            System.err.println(e);
        }
        return conexion;
    }

    public static void main(String[] args) {
        Connection conexion1 =  ConexionSimple.getInstance();
        Connection conexion2 =  ConexionSimple.getInstance();
        System.out.println(conexion2 == conexion1);
    }
}
