package examenBD1.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static Connection conexion;
    private static final String URL_BD = "jdbc:sqlite:baseDatos/Books.db";
    private Conexion(){
        try {
            conexion = DriverManager.getConnection(URL_BD);
        } catch (SQLException e) {
            System.err.println(e);;
        }
    }

    public static Connection getConexion() {
        new Conexion();
        return conexion;
    }

    public static void main(String[] args) {
        System.out.println(getConexion());
        System.out.println(getConexion());
    }
}
