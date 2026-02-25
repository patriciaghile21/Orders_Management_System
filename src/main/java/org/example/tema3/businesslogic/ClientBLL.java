package org.example.tema3.businesslogic;

import org.example.tema3.dataaccess.ClientDAO;
import org.example.tema3.model.Client;

import java.util.List;

/**
 * BLL for managing clients.
 * Handles client operations by validating data and calling DAO methods.
 */

public class ClientBLL {
    private final ClientDAO clientDAO = new ClientDAO();

    /**
     * Validates the given client and adds it to the database.
     */
    public void addClient(Client client) {
        validateClient(client);
        clientDAO.addClient(client);
    }

    /**
     * Validates the client and updates their information in the database.
     */
    public void updateClient(Client client) {
        validateClient(client);
        clientDAO.updateClient(client);
    }

    /**
     * Deletes the specified client if the ID is valid.
     */
    public void deleteClient(Client client) {
        if (client == null || client.getClientId() <= 0) {
            throw new IllegalArgumentException("Invalid client ID.");
        }
        clientDAO.deleteClient(client);
    }

    /**
     * Retrieves a client from the database by their ID.
     */
    public Client getClientById(int id) {
        return clientDAO.getClientById(id);
    }

    /**
     *  Returns a list of all clients from the database.
     */
    public List<Client> getAllClients() {
        return clientDAO.getAllClients();
    }

    /**
     *  Checks if the client's data is valid and
     *  throws an exception if validation fails.
     */
    private void validateClient(Client client) {
        if (client.getName() == null || client.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Client name is required.");
        }
        if (client.getEmail() == null || !client.getEmail().contains("@") || !client.getEmail().contains(".")) {
            throw new IllegalArgumentException("Invalid email address.");
        }

        if (client.getAge() <= 0 || client.getAge() > 120) {
            throw new IllegalArgumentException("Age must be between 1 and 120.");
        }
        if (client.getAddress() == null || client.getAddress().trim().isEmpty()) {
            throw new IllegalArgumentException("Address is required.");
        }
    }
}

