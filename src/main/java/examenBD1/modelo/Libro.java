package examenBD1.modelo;

import java.util.Objects;

public class Libro {
    /*CREATE TABLE IF NOT EXISTS "books" (
isbn TEXT NOT NULL PRIMARY KEY,
title TEXT NOT NULL,
author TEXT NOT NULL,
description TEXT NOT NULL,
number_of_pages INTEGER NOT NULL
);*/
    private String isbn;
    private String titulo;
    private String autor;
    private String descripcion;
    private int numeroPaginas;

    public Libro(String isbn, String titulo, String autor,
                 String descripcion, int numeroPaginas) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.descripcion = descripcion;
        this.numeroPaginas = numeroPaginas;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Libro libro = (Libro) o;
        return Objects.equals(isbn.toLowerCase(), libro.isbn.toLowerCase());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(isbn);
    }
    //isbn,titulo,autor,numero de páginas

    @Override
    public String toString() {
        return String.format("%s,%s,%s,%d", isbn, titulo, autor, numeroPaginas);
    }

    public static void main(String[] args) {
        Libro libro = new Libro(
                "isbn", "El quijote", "Cervantes", "libro clásico", 1000);
        System.out.println(libro);
    }
}
