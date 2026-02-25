package org.example.tema3.presentation;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.tema3.businesslogic.ClientBLL;
import org.example.tema3.businesslogic.ProductBLL;
import org.example.tema3.businesslogic.OrderBLL;
import org.example.tema3.model.Client;
import org.example.tema3.model.Product;
import org.example.tema3.model.Order;
import org.example.tema3.model.OrderView;
import org.example.tema3.businesslogic.ReflectionUtility;

import java.util.List;
import java.util.Optional;

/**
 * Handles the GUI logic for managing orders using JavaFX.
 * Enables users to create new orders by selecting clients and products,
 * validate stock availability, view existing orders, and interact with
 * the BLL to make changes.
 */

public class OrderController {

    @FXML
    private ComboBox<Client> selectClientComboBox;
    @FXML
    private ComboBox<Product> selectProductComboBox;
    @FXML
    private TextField quantityOrderField;
    @FXML
    private TableView<OrderView> tasksTable;
    @FXML
    private TableColumn<OrderView, Integer> idOrderColumn;
    @FXML
    private TableColumn<OrderView, String> clientColumn;
    @FXML
    private TableColumn<OrderView, String> productColumn;
    @FXML
    private TableColumn<OrderView, Integer> quantityOrderColumn;


    private ClientBLL clientBLL = new ClientBLL();
    private ProductBLL productBLL = new ProductBLL();
    private OrderBLL orderBLL = new OrderBLL();

    public void initialize() {
        populateClients();
        populateProducts();

        idOrderColumn.setCellValueFactory(new PropertyValueFactory<>("orderId"));
        clientColumn.setCellValueFactory(new PropertyValueFactory<>("clientName"));
        productColumn.setCellValueFactory(new PropertyValueFactory<>("productName"));
        quantityOrderColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
    }

    private void populateClients() {
        try {
            ObservableList<Client> clients = FXCollections.observableArrayList(clientBLL.getAllClients());
            selectClientComboBox.setItems(clients);
        } catch (Exception e) {
            showErrorMessage("Error loading clients: " + e.getMessage());
        }
    }

    private void populateProducts() {
        try {
            ObservableList<Product> products = FXCollections.observableArrayList(productBLL.getAllProducts());
            selectProductComboBox.setItems(products);
        } catch (Exception e) {
            showErrorMessage("Error loading products: " + e.getMessage());
        }
    }

    public void onSelectClientComboAction(ActionEvent actionEvent) {
        Optional.ofNullable(selectClientComboBox.getValue())
                .ifPresent(client -> System.out.println("Selected Client: " + client.getName()));
    }

    public void onSelectProductComboAction(ActionEvent actionEvent) {
        Optional.ofNullable(selectProductComboBox.getValue())
                .ifPresent(product -> System.out.println("Selected Product: " + product.getProductName()));
    }

    public void onPlaceOrderButtonAction(ActionEvent actionEvent) {
        Client selectedClient = selectClientComboBox.getValue();
        Product selectedProduct = selectProductComboBox.getValue();
        String quantityText = quantityOrderField.getText().trim();

        if (selectedClient == null || selectedProduct == null) {
            showErrorMessage("Please select both a client and a product.");
            return;
        }

        Optional.ofNullable(quantityText)
                .filter(q -> !q.isEmpty())
                .map(Integer::parseInt)
                .filter(qty -> qty > 0)
                .ifPresentOrElse(
                        quantity -> {
                            Order order = new Order(selectedClient.getClientId(), selectedProduct.getProductId(), quantity);
                            boolean orderCreated = orderBLL.validateAndCreateOrder(order);

                            if (orderCreated) {
                                selectedProduct.setStockQuantity(selectedProduct.getStockQuantity() - quantity);
                                productBLL.updateProduct(selectedProduct);
                                showInfoMessage("Order placed successfully!");
                                onViewOrdersButtonAction(null);
                            } else {
                                showErrorMessage("Failed to place the order. Make sure there is enough stock.");
                            }
                        },
                        () -> showErrorMessage("Quantity must be a valid positive number.")
                );
    }

    private void showErrorMessage(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText("Invalid Operation");
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void onViewOrdersButtonAction(ActionEvent actionEvent) {
        try {
            List<OrderView> orderList = orderBLL.getAllOrdersWithNames();
            ReflectionUtility.populateTableWithReflection(tasksTable, orderList);
        } catch (Exception e) {
            showErrorMessage("Failed to load orders: " + e.getMessage());
        }
    }


    private void showInfoMessage(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText("Operation Completed");
        alert.setContentText(message);
        alert.showAndWait();
    }

}
