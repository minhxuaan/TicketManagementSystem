/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PaymentDAO {
    private Connection conn;

    public PaymentDAO() {
        conn = DBconnect.getConnection();
    }

    // Lấy danh sách thanh toán theo ticketId
    public List<Payment> getPaymentsByTicketId(int ticketId) {
        List<Payment> list = new ArrayList<>();
        String sql = "SELECT * FROM payments WHERE ticket_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, ticketId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Payment p = new Payment();
                p.setId(rs.getInt("id"));
                p.setTicketId(rs.getInt("ticket_id"));
                p.setAmount(rs.getBigDecimal("amount"));
                p.setMethod(rs.getString("method"));
                p.setPaidAt(rs.getTimestamp("paid_at"));
                p.setTransactionCode(rs.getString("transaction_code"));
                list.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // Thêm thanh toán mới
     public int addPayment(Payment payment) throws SQLException {
        String sql = "INSERT INTO payments (ticket_id, amount, method, transaction_code, method_detail) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBconnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, payment.getTicketId());
            ps.setBigDecimal(2, payment.getAmount());
            ps.setString(3, payment.getMethod());
            ps.setString(4, payment.getTransactionCode());
            ps.setString(5, payment.getMethodDetail());

            int rows = ps.executeUpdate();
            if (rows == 0) {
                throw new SQLException("Insert payment failed, no rows affected.");
            }

            // ✅ Lấy ID auto_increment
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                } else {
                    throw new SQLException("Insert payment failed, no ID obtained.");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }
    }

    // (Tùy chọn) Nếu bạn có cần thêm các hàm khác, ví dụ lấy payment theo ID
    public Payment getPaymentById(int id) throws SQLException {
        String sql = "SELECT * FROM payments WHERE id = ?";
        try (Connection conn = DBconnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Payment p = new Payment();
                    p.setId(rs.getInt("id"));
                    p.setTicketId(rs.getInt("ticket_id"));
                    p.setAmount(rs.getBigDecimal("amount"));
                    p.setMethod(rs.getString("method"));
                    p.setTransactionCode(rs.getString("transaction_code"));
                    p.setPaidAt(rs.getTimestamp("paid_at"));
                    return p;
                }
            }
        }
        return null;
    }


    // Xóa thanh toán
    public boolean deletePayment(int id) {
        String sql = "DELETE FROM payments WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}

