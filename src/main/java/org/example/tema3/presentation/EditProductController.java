package org.example.tema3.presentation;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TextField;
import org.example.tema3.businesslogic.ProductBLL;
import org.example.tema3.model.Product;

/**
 * Handles the GUI logic for editing a product using JavaFX.
 * Loads product data into fields, allows modification, validates inputs,
 * and updates the product through the BLL.
 */

public class EditProductController {

    @FXML
    private TextField idProductField;
    @FXML
    private TextField nameProductField;
    @FXML
    private TextField priceField;
    @FXML
    private TextField quantityField;

    private ProductBLL productBLL = new ProductBLL();
    private Product productToEdit;

    public void setProductToEdit(Product product) {
        this.productToEdit = product;

        if (product != null) {
            idProductField.setText(String.valueOf(product.getProductId()));
            nameProductField.setText(product.getProductName());
            priceField.setText(String.valueOf(product.getPrice()));
            quantityField.setText(String.valueOf(product.getStockQuantity()));
        }
    }

    public void onEditButton2(ActionEvent actionEvent) {
        // Retrieve the updated values from the form
        String name = nameProductField.getText().trim();
        String priceText = priceField.getText().trim();
        String quantityText = quantityField.getText().trim();

        if (name.isEmpty() || priceText.isEmpty() || quantityText.isEmpty()) {
            showErrorMessage("Please fill in all fields.");
            return;
        }

        double price;
        try {
            price = Double.parseDouble(priceText);
        } catch (NumberFormatException e) {
            showErrorMessage("Price must be a valid number.");
            return;
        }

        int quantity;
        try {
            quantity = Integer.parseInt(quantityText);
        } catch (NumberFormatException e) {
            showErrorMessage("Quantity must be a valid integer.");
            return;
        }

        productToEdit.setProductName(name);
        productToEdit.setPrice(price);
        productToEdit.setStockQuantity(quantity);

        try {
            productBLL.updateProduct(productToEdit);
            showInfoMessage("Product updated successfully.");
        } catch (IllegalArgumentException e) {
            showErrorMessage("Error updating product: " + e.getMessage());
        }
    }

    private void showErrorMessage(String message) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText("Invalid Operation");
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showInfoMessage(String message) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
