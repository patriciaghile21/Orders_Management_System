package org.example.tema3.presentation;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TextField;
import org.example.tema3.businesslogic.ProductBLL;
import org.example.tema3.model.Product;

/**
 * Handles the GUI logic for adding a new product using JavaFX.
 * Validates input fields, creates a product object, and passes it to the BLL.
 */

public class AddProductController {

    @FXML
    private TextField idProductFIled;
    @FXML
    private TextField nameProductField;
    @FXML
    private TextField priceField;
    @FXML
    private TextField quantityField;

    public void onAddButton2(ActionEvent actionEvent) {
        try {
            String productName = nameProductField.getText().trim();
            String priceText = priceField.getText().trim();
            String quantityText = quantityField.getText().trim();

            if (productName.isEmpty() || priceText.isEmpty() || quantityText.isEmpty()) {
                showErrorMessage("Please fill all fields.");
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

            int productId = 0;
            if (!idProductFIled.getText().trim().isEmpty()) {
                try {
                    productId = Integer.parseInt(idProductFIled.getText().trim());
                } catch (NumberFormatException e) {
                    showErrorMessage("Product ID must be a valid number.");
                    return;
                }
            }

            Product newProduct = new Product(productId, productName, price, quantity);

            ProductBLL productBLL = new ProductBLL();
            productBLL.addProduct(newProduct);

            showInfoMessage("Product added successfully.");

            clearFields();

        } catch (Exception e) {
            showErrorMessage("An error occurred while adding the product.");
        }
    }

    private void showErrorMessage(String message) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText("Invalid Input");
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

    private void clearFields() {
        idProductFIled.clear();
        nameProductField.clear();
        priceField.clear();
        quantityField.clear();
    }
}
