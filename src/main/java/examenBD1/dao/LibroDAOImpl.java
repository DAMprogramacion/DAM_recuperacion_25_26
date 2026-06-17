package examenBD1.dao;

import examenBD1.conexion.ConexionSingleton;
import examenBD1.modelo.Libro;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LibroDAOImpl implements LibroDAO{
    //necisto la conexion a la base de datos
    private static final Connection conexion = ConexionSingleton.getInstance();

    @Override
    public Libro buscarPorIsbn(String isbn) {
        Libro libro = null;
        String sql = "select * from books WHERE isbn = ?;";
        //creamos el objeto sentencia (PreparedStatement)
        try (PreparedStatement sentecia = conexion.prepareStatement(sql)) {
            sentecia.setString(1, isbn);  //preparar la sentencia
            ResultSet resultado = sentecia.executeQuery();
            //recorremos el resultSet
            if (resultado.next()) {
                String isbn_        = resultado.getString(1);
                String titulo       = resultado.getString("title");  //otra forma de hacerlo, es el nombre de la columna
                String autor        = resultado.getString(3);
                String descripcion  = resultado.getString(4);
                int numeroPaginas   = resultado.getInt(5);
                libro = new Libro(isbn, titulo, autor, descripcion, numeroPaginas);
            }

        } catch (SQLException e) {
            System.err.println(e);;
        }
        return libro;
    }

    @Override
    public List<Libro> buscarPorAutor(String autor) {
        List<Libro> libros = new ArrayList<>();
        String sql = "select * from books WHERE author = ?;";
        try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, autor);
            ResultSet resultado =  sentencia.executeQuery();
            if (resultado.next()) {
                String isbn        = resultado.getString(1);
                String titulo       = resultado.getString("title");  //otra forma de hacerlo, es el nombre de la columna
                String autor_        = resultado.getString(3);
                String descripcion  = resultado.getString(4);
                int numeroPaginas   = resultado.getInt(5);
                Libro libro = new Libro(isbn, titulo, autor, descripcion, numeroPaginas);
                libros.add(libro);
            }
        } catch (SQLException e) {
            System.err.println(e);
        }
        return libros;
    }

    @Override
    public boolean eliminarLibro(String isbn) {
        String sql = "DELETE FROM books WHERE isbn = ?;";
        int filasAfectadas = 0;
        try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, isbn);
            filasAfectadas = sentencia.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e);;
        }
        return filasAfectadas != 0;
    }

    @Override
    public boolean actualizarNumeroPaginas(String isbn, int numeroPaginas) {
        String sql = "UPDATE books SET number_of_pages = ? WHERE isbn = ?;";
        try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, numeroPaginas);
            sentencia.setString(2, isbn);
            int filasAfectadas = sentencia.executeUpdate();
            if (filasAfectadas != 0)
                return true;
        } catch (SQLException e) {
            System.out.println(e);
        }
        return false;
    }

    @Override
    public List<Libro> obtenerTodosLosLibros() {
        List<Libro> libros = new ArrayList<>();
        String sql = " select * from books ;";
        try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            ResultSet resultado = sentencia.executeQuery();
            while (resultado.next()) {
                String isbn        = resultado.getString(1);
                String titulo      = resultado.getString(2);
                String autor       = resultado.getString(3);
                String descripcion = resultado.getString(4);
                int numeroPaginas  = resultado.getInt(5);
                Libro libro = new Libro(isbn, titulo, autor, descripcion, numeroPaginas);
                libros.add(libro);
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return libros;
    }

    @Override
    public void insertarLibro(Libro libro) {
        String sql = " INSERT INTO books VALUES (?, ?, ?, ?, ?);";
        Libro libroBD = buscarPorIsbn(libro.getIsbn());
        if (libroBD != null) { //el libro ya está, no se puede insertar
            System.out.println("El libro ya está en la BD");
            return;
        }
        try (PreparedStatement sentecia = conexion.prepareStatement(sql)) {
            sentecia.setString(1, libro.getIsbn());
            sentecia.setString(2, libro.getTitulo());
            sentecia.setString(3, libro.getAutor());
            sentecia.setString(4, libro.getDescripcion());
            sentecia.setInt(5, libro.getNumeroPaginas());
            sentecia.executeUpdate();
            System.out.println("Libro insertado correctamente");
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {
        LibroDAO dao = new LibroDAOImpl();
        Libro libro = dao.buscarPorIsbn("isbn");
        System.out.println("Libro que no existe");
        System.out.println(libro);
        libro = dao.buscarPorIsbn("978-0-45418-287-3");
        System.out.println("Libro que si existe");
        System.out.println(libro);
        boolean exito = dao.eliminarLibro("isbn");
        System.out.println("borrando un libro que no existe: " + exito);
        exito = dao.eliminarLibro("978-8-42869-483-4");
        System.out.println("borrando un libro que no existe: " + exito);
        System.out.println("========");
        System.out.println(dao.buscarPorAutor("Dr. Vivienne Cross"));
        exito = dao.actualizarNumeroPaginas("978-0-45418-287-3", 1000 );
        System.out.printf("Actualizaas páginas del libro de isbne %s %B%n",
                "978-0-45418-287-3", exito);
        List<Libro> libros = dao.obtenerTodosLosLibros();
        System.out.printf("Nº libros: %d%n", libros.size());
        System.out.println("===================");
        Libro libro1 = new Libro("isbn2",
                "titulo2", "autor2", "decripción 2", 100);
        dao.insertarLibro(libro1);
    }
}
