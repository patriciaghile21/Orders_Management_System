package org.example.tema3.dataaccess;

import org.example.tema3.connection.ConnectionFactory;
import org.example.tema3.model.Order;
import org.example.tema3.model.OrderView;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO for order entities.
 * Handles creating orders, checking stock and client existence
 * and retrieving order details with client and product names.
 */

public class OrderDAO extends AbstractDAO<Order> {

    /**
     * Inserts a new order and updates the product stock.
     */
    public boolean createOrder(Order order) {
        String updateStockSql = "UPDATE products SET stock_quantity = stock_quantity - ? WHERE product_id = ?";
        try (Connection conn = ConnectionFactory.getConnection()) {
            conn.setAutoCommit(false);

            insert(order);

            try (PreparedStatement updateStmt = conn.prepareStatement(updateStockSql)) {
                updateStmt.setInt(1, order.getQuantity());
                updateStmt.setInt(2, order.getProductId());
                updateStmt.executeUpdate();
            }

            conn.commit();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Checks if a product exists and if it has enough stock for the requested quantity.
     */
    public boolean checkProductExistsAndHasStock(int productId, int quantity) {
        String checkStockSql = "SELECT stock_quantity FROM products WHERE product_id = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement checkStmt = conn.prepareStatement(checkStockSql)) {

            checkStmt.setInt(1, productId);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                int currentStock = rs.getInt("stock_quantity");
                return currentStock >= quantity;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Checks if a client with the given ID exists in the database.
     */
    public boolean checkClientExists(int clientId) {
        String checkClientSql = "SELECT client_id FROM clients WHERE client_id = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(checkClientSql)) {

            stmt.setInt(1, clientId);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Retrieves all orders with client and product names for display purposes.
     */
    public List<OrderView> getAllOrdersWithNames() {
        List<OrderView> orderViews = new ArrayList<>();
        String sql = "SELECT o.order_id, c.name AS client_name, p.product_name, o.quantity " +
                "FROM orders o " +
                "JOIN clients c ON o.client_id = c.client_id " +
                "JOIN products p ON o.product_id = p.product_id";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("order_id");
                String clientName = rs.getString("client_name");
                String productName = rs.getString("product_name");
                int quantity = rs.getInt("quantity");

                OrderView ov = new OrderView(id, clientName, productName, quantity);
                orderViews.add(ov);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return orderViews;
    }
}