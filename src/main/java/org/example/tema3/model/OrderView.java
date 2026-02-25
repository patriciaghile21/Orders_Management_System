package org.example.tema3.model;

/**
* This class represents an order with id, client name, product name and quantity properties.
* It is used in the controller class for GUI to show order details.
 */

public class OrderView {
    private int orderId;
    private String clientName;
    private String productName;
    private int quantity;

    public OrderView(int orderId, String clientName, String productName, int quantity) {
        this.orderId = orderId;
        this.clientName = clientName;
        this.productName = productName;
        this.quantity = quantity;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getClientName() {
        return clientName;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantity() {
        return quantity;
    }
}
