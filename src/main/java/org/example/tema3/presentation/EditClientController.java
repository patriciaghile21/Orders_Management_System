package org.example.tema3.presentation;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TextField;
import org.example.tema3.businesslogic.ClientBLL;
import org.example.tema3.model.Client;

/**
 * Handles the GUI logic for editing a client using JavaFX.
 * Loads client data into fields, allows modification, validates inputs,
 * and updates the client through the BLL.
 */

public class EditClientController {

    @FXML
    private TextField idClientField1;
    @FXML
    private TextField nameClientField1;
    @FXML
    private TextField emailField1;
    @FXML
    private TextField ageField1;
    @FXML
    private TextField addressField1;

    private ClientBLL clientBLL = new ClientBLL();

    private Client clientToEdit;

    public void setClientToEdit(Client client) {
        this.clientToEdit = client;

        if (client != null) {
            idClientField1.setText(String.valueOf(client.getClientId()));
            nameClientField1.setText(client.getName());
            emailField1.setText(client.getEmail());
            ageField1.setText(String.valueOf(client.getAge()));
            addressField1.setText(client.getAddress());
        }
    }

    public void onEditButton(ActionEvent actionEvent) {
        String name = nameClientField1.getText().trim();
        String email = emailField1.getText().trim();
        String address = addressField1.getText().trim();

        if (name.isEmpty() || email.isEmpty() || address.isEmpty()) {
            showErrorMessage("Please fill in all fields.");
            return;
        }

        int age;
        try {
            age = Integer.parseInt(ageField1.getText().trim());
        } catch (NumberFormatException e) {
            showErrorMessage("Age must be a valid number.");
            return;
        }

        clientToEdit.setName(name);
        clientToEdit.setEmail(email);
        clientToEdit.setAge(age);
        clientToEdit.setAddress(address);

        try {
            clientBLL.updateClient(clientToEdit);
            showInfoMessage("Client updated successfully.");
        } catch (IllegalArgumentException e) {
            showErrorMessage("Error updating client: " + e.getMessage());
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
