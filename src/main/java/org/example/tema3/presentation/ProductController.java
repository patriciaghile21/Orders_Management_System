package org.example.tema3.presentation;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;
import org.example.tema3.businesslogic.ProductBLL;
import org.example.tema3.businesslogic.ReflectionUtility;
import org.example.tema3.model.Product;

import java.io.IOException;
import java.util.List;

/**
 * Handles the GUI logic for product management using JavaFX.
 * Allows the user to delete and view products,
 * and also to navigate between windows for other operations.
 */

public class ProductController {

    @FXML
    private TableView<Product> productsTable;
    @FXML
    private TableColumn<Product, Integer> idProductColumn;
    @FXML
    private TableColumn<Product, String> nameProductColumn;
    @FXML
    private TableColumn<Product, Double> priceColumn;
    @FXML
    private TableColumn<Product, Integer> stockProductColumn;

    private ProductBLL productBLL = new ProductBLL();

    public void onAddProductButton() {
        loadNewWindow("/org/example/tema3/add_product.fxml");
    }

    public void onViewProductsButton() {
        try {
            List<Product> products = productBLL.getAllProducts();
            ReflectionUtility.populateTableWithReflection(productsTable, products);
        } catch (Exception e) {
            showErrorMessage("Error fetching products: " + e.getMessage());
        }
    }

    public void onEditProductButton() {
        Product selectedProduct = productsTable.getSelectionModel().getSelectedItem();

        if (selectedProduct == null) {
            showErrorMessage("No product selected. Please select a product to edit.");
            return;
        }

        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/org/example/tema3/edit_product.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.show();

            EditProductController editProductController = fxmlLoader.getController();
            editProductController.setProductToEdit(selectedProduct);

        } catch (IOException e) {
            showErrorMessage("Error loading edit product window: " + e.getMessage());
        }
    }

    public void onDeleteProductButton() {
        try {
            Product selectedProduct = productsTable.getSelectionModel().getSelectedItem();

            if (selectedProduct == null) {
                showErrorMessage("No product selected. Please select a product to delete.");
                return;
            }

            productBLL.deleteProduct(selectedProduct);
            showInfoMessage("Product deleted successfully.");
            onViewProductsButton();

        } catch (IllegalArgumentException e) {
            showErrorMessage("Error: " + e.getMessage());
        }
    }

    public void onBackProductButton() {
        loadNewWindow("/org/example/tema3/hello2.fxml");
    }

    private void loadNewWindow(String fxmlPath) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(fxmlPath));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) scene.getWindow();
            if (stage == null) {
                stage = new Stage();
            }
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            showErrorMessage("Error loading window: " + e.getMessage());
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
