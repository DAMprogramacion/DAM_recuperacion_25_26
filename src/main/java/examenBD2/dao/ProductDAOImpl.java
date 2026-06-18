package examenBD2.dao;

import examenBD2.conexion.ConexionSimple;
import examenBD2.modelo.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductDAOImpl implements ProductDAO{
    private Connection conexion = ConexionSimple.getInstance();

    @Override
    public void insert(Product product) {
        String sql = "INSERT INTO products VALUES (?, ?, ?, ?);";
        Product productBD = findById(product.getId());
        if (productBD != null) {
            System.out.println("Ya existe el producto");
            return;
        }
        try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, product.getId());
            sentencia.setString(2, product.getName());
            sentencia.setString(3, product.getCategory());
            sentencia.setDouble(4, product.getPrice());
            sentencia.executeUpdate();
            System.out.println("Insertado producto");
        } catch (SQLException e) {
            System.err.println(e);
        }
    }

    @Override
    public Product findById(int id) {
        Product product = null;
        String sql = " SELECT * FROM products WHERE id = ?;";
        try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, id);
            ResultSet resultado = sentencia.executeQuery();
            if (resultado.next()){
              //  int id_         = resultado.getInt(1);
                String name     = resultado.getString(2);
                String category = resultado.getString(3);
                double price    = resultado.getDouble(4);
                product = new Product(id, name, category, price);
            }
        } catch (SQLException e) {
            System.err.println(e);
        }
        return product;
    }

    @Override
    public List<Product> findAll() {
        List<Product> products = new ArrayList<>();
        String sql = "select * from products ;";
        try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            ResultSet resultado = sentencia.executeQuery();
            while (resultado.next()){
                int id          = resultado.getInt(1);
                String name     = resultado.getString(2);
                String category = resultado.getString(3);
                double price    = resultado.getDouble(4);
                Product product = new Product(id, name, category, price);
                products.add(product);
            }
        } catch (SQLException e) {
            System.err.println(e);
        }
        return products;
    }

    @Override
    public boolean update(Product product) {
        String sql = "UPDATE products SET price = ? WHERE id = ?;";
        Product productBD = findById(product.getId());
        if (productBD == null) {
            System.out.println("No existe el producto");
            return false;
        }
        try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setDouble(1, product.getPrice());
            sentencia.setInt(2, product.getId());
            int filasAfectadas = sentencia.executeUpdate();
            if (filasAfectadas != 0)
                return true;
        } catch (SQLException e) {
            System.err.println(e);
        }
        return false;
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM  products WHERE id = ?;";
        Product productBD = findById(id);
        if (productBD == null) {
            System.out.println("No existe el producto");
            return false;
        }
        try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, id);
            int filasAfectadas = sentencia.executeUpdate();
            if (filasAfectadas != 0) {
                System.out.println("Borrado producto");
                return true;
            }
        } catch (SQLException e) {
            System.err.println(e);
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println("=========SELECT==========");
        ProductDAO dao = new ProductDAOImpl();
        System.out.printf("Nº de productos: %d%n", dao.findAll().size());
        System.out.println("Producto con id 10");
        System.out.println(dao.findById(10));
        System.out.println("Producto con id 1000");
        System.out.println(dao.findById(1000));
        System.out.println("=========INSERT==========");
        Product newProduct = new Product(102, "colonia", "perfumeria", 2.23);
        dao.insert(newProduct);
        System.out.println("=========UPDATE==========");
        Product updateProduct = new Product(102, "", "", 20);
        boolean exito =  dao.update(updateProduct);
        System.out.printf("Actualizado producto: %B%n", exito);
        System.out.println(dao.findById(updateProduct.getId()));
        updateProduct.setId(1000);
        dao.update(updateProduct);
        System.out.println("=========DELETE==========");
        exito = dao.delete(100);
        System.out.printf("Borrado producto: %B%n", exito);
        exito = dao.delete(1000);
        System.out.printf("Borrado producto: %B%n", exito);



    }
}
