package org.example.tema3.presentation;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

/**
* Handles the main menu interactions and navigates to different windows
 * for clients, products, and orders using JavaFX.
*/

public class HelloController {

    @FXML
    public void onClientsButton(ActionEvent actionEvent) {
        loadNewWindow("/org/example/tema3/client.fxml", "Clients Management");
    }

    @FXML
    public void onProductsButton(ActionEvent actionEvent) {
        loadNewWindow("/org/example/tema3/product.fxml", "Products Management");
    }

    @FXML
    public void onOrdersButton(ActionEvent actionEvent) {
        loadNewWindow("/org/example/tema3/orders.fxml", "Orders Management");
    }

    private void loadNewWindow(String fxmlPath, String title) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(fxmlPath));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = new Stage();
            stage.setTitle(title);
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
