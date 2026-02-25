package org.example.tema3.presentation;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;
import org.example.tema3.businesslogic.ClientBLL;
import org.example.tema3.businesslogic.ReflectionUtility;
import org.example.tema3.model.Client;

import java.io.IOException;
import java.util.List;

/**
 * Handles the GUI logic for client management using JavaFX.
 * Allows the user to delete and view clients,
 * and also to navigate between windows for other operations.
 */

public class ClientController {

    @FXML
    private TableView<Client> clientsTable;
    @FXML
    private TableColumn<Client, Integer> idClientColumn;
    @FXML
    private TableColumn<Client, String> nameClientColumn;
    @FXML
    private TableColumn<Client, String> emailColumn;
    @FXML
    private TableColumn<Client, Integer> ageColumn;
    @FXML
    private TableColumn<Client, String> addressColumn;

    private ClientBLL clientBLL = new ClientBLL();

        public void onAddClientButton() {
        loadNewWindow("/org/example/tema3/add_client.fxml");
    }

    public void onViewClientsButton() {
        try {
            List<Client> clients = clientBLL.getAllClients();
            ReflectionUtility.populateTableWithReflection(clientsTable, clients);
        } catch (Exception e) {
            showErrorMessage("Error fetching clients: " + e.getMessage());
        }
    }

    public void onEditClientButton() {
        Client selectedClient = clientsTable.getSelectionModel().getSelectedItem();

        if (selectedClient == null) {
            showErrorMessage("No client selected. Please select a client to edit.");
            return;
        }

        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/org/example/tema3/edit_client.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.show();

            EditClientController editClientController = fxmlLoader.getController();
            editClientController.setClientToEdit(selectedClient);

        } catch (IOException e) {
            showErrorMessage("Error loading edit client window: " + e.getMessage());
        }
    }

    public void onDeleteClientButton() {
        try {
            Client selectedClient = clientsTable.getSelectionModel().getSelectedItem();

            if (selectedClient == null) {
                showErrorMessage("No client selected. Please select a client to delete.");
                return;
            }

            clientBLL.deleteClient(selectedClient);

            showInfoMessage("Client deleted successfully.");

            onViewClientsButton();

        } catch (IllegalArgumentException e) {
            showErrorMessage("Error: " + e.getMessage());
        }
    }

    public void onBackClientButton() {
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
