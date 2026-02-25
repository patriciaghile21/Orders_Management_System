package org.example.tema3.presentation;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TextField;
import org.example.tema3.businesslogic.ClientBLL;
import org.example.tema3.model.Client;

/**
 * Handles the GUI logic for adding a new client using JavaFX.
 * Validates input fields, creates a client object, and passes it to the BLL.
 */


public class AddClientController {

    @FXML
    private TextField idClientField;
    @FXML
    private TextField nameClientField;
    @FXML
    private TextField emailField;
    @FXML
    private TextField ageField;
    @FXML
    private TextField addressField;

    public void onAddButton(ActionEvent actionEvent) {
        try {
            String name = nameClientField.getText().trim();
            String email = emailField.getText().trim();
            String address = addressField.getText().trim();

            if (name.isEmpty() || email.isEmpty() || address.isEmpty()) {
                showErrorMessage("Please fill all fields.");
                return;
            }

            int age;
            try {
                age = Integer.parseInt(ageField.getText().trim());
            } catch (NumberFormatException e) {
                showErrorMessage("Age must be a valid number.");
                return;
            }

            int clientId = 0;
            if (!idClientField.getText().trim().isEmpty()) {
                try {
                    clientId = Integer.parseInt(idClientField.getText().trim());
                } catch (NumberFormatException e) {
                    showErrorMessage("Client ID must be a valid number.");
                    return;
                }
            }

            Client newClient = new Client(clientId, name, email, age, address);

            ClientBLL clientBLL = new ClientBLL();
            clientBLL.addClient(newClient);

            showInfoMessage("Client added successfully.");

            clearFields();

        } catch (Exception e) {

            showErrorMessage("An error occurred while adding the client.");
        }
    }

    public void onEditButton(ActionEvent actionEvent) {}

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
        idClientField.clear();
        nameClientField.clear();
        emailField.clear();
        ageField.clear();
        addressField.clear();
    }
}
