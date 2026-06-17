package examenBD1.dao;

import examenBD1.modelo.Libro;

import java.util.List;

public interface LibroDAO {
    Libro buscarPorIsbn(String isbn);
    List<Libro> buscarPorAutor(String autor);
    boolean eliminarLibro(String isbn);
    boolean actualizarNumeroPaginas(String isbn, int numeroPaginas);
    List<Libro> obtenerTodosLosLibros();
    void insertarLibro (Libro libro);
}
