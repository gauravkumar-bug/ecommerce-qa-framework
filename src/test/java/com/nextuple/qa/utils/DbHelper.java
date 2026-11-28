package com.nextuple.qa.utils;

import java.sql.*;
import java.util.UUID;

/** Mini order/inventory database (H2 in-memory) to practise SQL + JDBC validation. */
public class DbHelper implements AutoCloseable {
    private final Connection conn;

    public DbHelper() throws SQLException {
        conn = DriverManager.getConnection("jdbc:h2:mem:" + UUID.randomUUID());
        try (Statement st = conn.createStatement()) {
            st.execute("CREATE TABLE products (id INT PRIMARY KEY, name VARCHAR(100), stock INT)");
            st.execute("CREATE TABLE orders (id INT AUTO_INCREMENT PRIMARY KEY, product_id INT, qty INT, status VARCHAR(20))");
            st.execute("INSERT INTO products VALUES (1, 'Backpack', 10), (2, 'Bike Light', 3)");
        }
    }

    public int getStock(int productId) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement("SELECT stock FROM products WHERE id = ?")) {
            ps.setInt(1, productId);
            ResultSet rs = ps.executeQuery();
            rs.next();
            return rs.getInt(1);
        }
    }

    /** Creates an order with status CREATED and reduces stock. Fails if stock is too low. */
    public int placeOrder(int productId, int qty) throws SQLException {
        if (getStock(productId) < qty) {
            throw new IllegalStateException("Insufficient stock");
        }
        try (PreparedStatement ps = conn.prepareStatement(
                "UPDATE products SET stock = stock - ? WHERE id = ?")) {
            ps.setInt(1, qty);
            ps.setInt(2, productId);
            ps.executeUpdate();
        }
        try (PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO orders (product_id, qty, status) VALUES (?, ?, 'CREATED')",
                Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, productId);
            ps.setInt(2, qty);
            ps.executeUpdate();
            ResultSet keys = ps.getGeneratedKeys();
            keys.next();
            return keys.getInt(1);
        }
    }

    public String getOrderStatus(int orderId) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement("SELECT status FROM orders WHERE id = ?")) {
            ps.setInt(1, orderId);
            ResultSet rs = ps.executeQuery();
            rs.next();
            return rs.getString(1);
        }
    }

    public void updateStatus(int orderId, String status) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement("UPDATE orders SET status = ? WHERE id = ?")) {
            ps.setString(1, status);
            ps.setInt(2, orderId);
            ps.executeUpdate();
        }
    }

    /** Cancels an order and returns stock. Not allowed after SHIPPED/DELIVERED. */
    public void cancelOrder(int orderId) throws SQLException {
        String status = getOrderStatus(orderId);
        if (status.equals("SHIPPED") || status.equals("DELIVERED")) {
            throw new IllegalStateException("Cannot cancel after shipment");
        }
        try (PreparedStatement ps = conn.prepareStatement(
                "UPDATE products SET stock = stock + (SELECT qty FROM orders WHERE id = ?) " +
                "WHERE id = (SELECT product_id FROM orders WHERE id = ?)")) {
            ps.setInt(1, orderId);
            ps.setInt(2, orderId);
            ps.executeUpdate();
        }
        updateStatus(orderId, "CANCELLED");
    }

    @Override
    public void close() throws SQLException {
        conn.close();
    }
}
