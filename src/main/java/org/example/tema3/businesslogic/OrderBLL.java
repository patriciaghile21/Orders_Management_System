package org.example.tema3.businesslogic;

import org.example.tema3.dataaccess.OrderDAO;
import org.example.tema3.model.Order;
import org.example.tema3.model.OrderView;

import java.util.List;

/**
 * BLL for managing orders.
 * Handles order operations by validating data and calling DAO methods.
 */

public class OrderBLL {
    private final OrderDAO orderDAO;

    public OrderBLL() {
        this.orderDAO = new OrderDAO();
    }

    /**
     *  Validates the order then creates it if all checks pass.
     */
    public boolean validateAndCreateOrder(Order order) {
        if (order.getQuantity() <= 0) {
            System.out.println("Invalid order quantity. Quantity must be greater than zero.");
            return false;
        }

        boolean isProductValid = orderDAO.checkProductExistsAndHasStock(order.getProductId(), order.getQuantity());
        if (!isProductValid) {
            System.out.println("Under-stock or Product not found.");
            return false;
        }

        boolean isClientValid = orderDAO.checkClientExists(order.getClientId());
        if (!isClientValid) {
            System.out.println("Client does not exist.");
            return false;
        }

        return orderDAO.createOrder(order);
    }

    /**
     *  Retrieves a list of all orders, including client and product names, for display purposes.
     */
    public List<OrderView> getAllOrdersWithNames() {
        return orderDAO.getAllOrdersWithNames();
    }

} 