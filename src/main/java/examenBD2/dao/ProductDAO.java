package examenBD2.dao;

import examenBD2.modelo.Product;

import java.util.List;

public interface ProductDAO {
    void insert(Product product);
    Product findById(int id);
    List<Product> findAll();
    boolean update(Product product);
    boolean delete(int id);
}
