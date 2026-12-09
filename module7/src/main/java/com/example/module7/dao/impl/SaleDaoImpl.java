package com.example.module7.dao.impl;

import com.example.module7.config.DatabaseConnection;
import com.example.module7.dao.SaleDao;
import com.example.module7.model.Sale;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SaleDaoImpl implements SaleDao {

    @Override
    public void addSale(Sale sale) {
        String query = "INSERT INTO sales (customer_id, book_id, quantity, total_price, sale_date) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, sale.getCustomerId());
            pstmt.setInt(2, sale.getBookId());
            pstmt.setInt(3, sale.getQuantity());
            pstmt.setDouble(4, sale.getTotalPrice());
            pstmt.setDate(5, Date.valueOf(sale.getSaleDate()));
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public ObservableList<Sale> findAllSales() {
        ObservableList<Sale> list = FXCollections.observableArrayList();
        String query = "SELECT s.*, c.name AS customer_name, b.title AS book_title " +
                "FROM sales s " +
                "JOIN customers c ON s.customer_id = c.customer_id " +
                "JOIN books b ON s.book_id = b.book_id";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                list.add(new Sale(
                        rs.getInt("sale_id"),
                        rs.getInt("customer_id"),
                        rs.getInt("book_id"),
                        rs.getInt("quantity"),
                        rs.getDouble("total_price"),
                        rs.getDate("sale_date").toLocalDate(),
                        rs.getString("customer_name"),
                        rs.getString("book_title")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void updateSale(Sale sale) {
        String query = "UPDATE sales SET customer_id = ?, book_id = ?, quantity = ?, total_price = ?, sale_date = ? WHERE sale_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, sale.getCustomerId());
            pstmt.setInt(2, sale.getBookId());
            pstmt.setInt(3, sale.getQuantity());
            pstmt.setDouble(4, sale.getTotalPrice());
            pstmt.setDate(5, Date.valueOf(sale.getSaleDate()));
            pstmt.setInt(6, sale.getSaleId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteSale(int saleId) {
        String query = "DELETE FROM sales WHERE sale_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, saleId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}