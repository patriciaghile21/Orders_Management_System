package org.example.tema3.dataaccess;

import org.example.tema3.model.Client;

import java.util.List;

/**
 * DAO for client entities.
 * Has methods to add, find, update, and delete clients in the database (inherited from AbstractDAO).
 */

public class ClientDAO extends AbstractDAO<Client> {

    /**
     * Inserts a new client into the database calling the AbstractDAO method insert.
     */
    public void addClient(Client client) {
        insert(client);
    }

    /**
     * Retrieves a client from the database by their ID.
     */
    public Client getClientById(int id) {
        return findById(id);
    }

    /**
     * Fetches a list of all clients from the database.
     */
    public List<Client> getAllClients() {
        return findAll();
    }

    /**
     * Updates an existing client's details in the database.
     */
    public void updateClient(Client client) {
        update(client);
    }

    /**
     * Removes a client from the database.
     */
    public void deleteClient(Client client) {
        delete(client);
    }
}