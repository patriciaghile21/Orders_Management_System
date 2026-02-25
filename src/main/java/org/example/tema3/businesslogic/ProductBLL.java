package org.example.tema3.businesslogic;

import org.example.tema3.dataaccess.ProductDAO;
import org.example.tema3.model.Product;

import java.util.List;

/**
 * BLL (Business Logic Layer) for managing products.
 * Handles product operations by validating data and calling DAO methods.
 */

public class ProductBLL {
    private final ProductDAO productDAO = new ProductDAO();

    /**
     * Validates the given product and adds it to the database.
     */
    public void addProduct(Product product) {
        validateProduct(product);
        productDAO.addProduct(product);
    }

    /**
     * Validates the product and updates their information in the database.
     */
    public void updateProduct(Product product) {
        validateProduct(product);
        productDAO.updateProduct(product);
    }

    /**
     * Deletes the specified product if the ID is valid.
     */
    public void deleteProduct(Product product) {
        if (product == null || product.getProductId() <= 0) {
            throw new IllegalArgumentException("Invalid product ID.");
        }
        productDAO.deleteProduct(product);
    }

    /**
     * Retrieves a product from the database by their ID.
     */
    public Product getProductById(int id) {
        return productDAO.getProductById(id);
    }

    /**
     *  Returns a list of all products from the database.
     */
    public List<Product> getAllProducts() {
        return productDAO.getAllProducts();
    }

    /**
     *  Checks if the product's data is valid and
     *  throws an exception if validation fails.
     */
    private void validateProduct(Product product) {
        if (product.getProductName() == null || product.getProductName().trim().isEmpty()) {
            throw new IllegalArgumentException("Product name is required.");
        }
        if (product.getPrice() < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        if (product.getStockQuantity() < 0) {
            throw new IllegalArgumentException("Stock quantity cannot be negative.");
        }
    }
}
