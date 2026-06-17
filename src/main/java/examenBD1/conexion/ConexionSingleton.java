package examenBD1.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionSingleton {
    //objeto conexión, nos permite conectar a la BD y ejecutar sentencias
    private static Connection conexion;
    //localización de la base de datos
    private static final String URL_BD = "jdbc:sqlite:baseDatos/Books.db";

    //el constructor va a inicializar la variable conexion
    //el constructor va a tener visibilidad privada, por el patrón Singleton
    private ConexionSingleton() {
        try {
            conexion = DriverManager.getConnection(URL_BD);
        } catch (SQLException e) {
            System.err.println(e);;
        }
    }
    //creamos un metodo public que devuelva la conexion
    public static Connection getInstance() {
        try { //si la conexión el null o está cerrada, hay que crear la conexión, llamando al constructor
            if (conexion == null || conexion.isClosed()){
                new ConexionSingleton();
            }

        } catch (SQLException e) {
            System.err.println(e);;
        }
        return conexion;
    }

    public static void main(String[] args) {
        System.out.println(getInstance());
        System.out.println(getInstance());
    }
}
