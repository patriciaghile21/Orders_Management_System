package org.example.tema3.dataaccess;

import org.example.tema3.model.Product;

import java.util.List;

/**
 * DAO for product entities.
 * Has methods to add, find, update, and delete products in the database (inherited from AbstractDAO).
 */

public class ProductDAO extends AbstractDAO<Product> {

    /**
     * Inserts a new product into the database calling the AbstractDAO method insert.
     */
    public void addProduct(Product product) {
        insert(product);
    }

    /**
     * Retrieves a product from the database by their ID.
     */
    public Product getProductById(int id) {
        return findById(id);
    }

    /**
     * Fetches a list of all products from the database.
     */
    public List<Product> getAllProducts() {
        return findAll();
    }

    /**
     * Updates an existing product's details in the database.
     */
    public void updateProduct(Product product) {
        update(product);
    }

    /**
     * Removes a product from the database.
     */
    public void deleteProduct(Product product) {
        delete(product);
    }
}
