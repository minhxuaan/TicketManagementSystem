/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TicketDAO {
    private Connection conn;

    public TicketDAO() {
        conn = DBconnect.getConnection();
    }
    public List<Ticket> getAllTickets() {
    List<Ticket> list = new ArrayList<>();
    String sql = "SELECT * FROM tickets ORDER BY booking_time DESC";
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Ticket t = new Ticket();
            t.setId(rs.getInt("id"));
            t.setShowtimeId(rs.getInt("showtime_id"));
            t.setSeatId(rs.getInt("seat_id"));
            t.setUserId(rs.getInt("user_id"));
            t.setBookingTime(rs.getTimestamp("booking_time"));
            t.setStatus(rs.getString("status"));
            list.add(t);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
}


    // Lấy danh sách vé theo userId
    public List<Ticket> getTicketsByUserId(int userId) {
        List<Ticket> list = new ArrayList<>();
        String sql = "SELECT * FROM tickets WHERE user_id = ? ORDER BY booking_time DESC";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Ticket t = new Ticket();
                t.setId(rs.getInt("id"));
                t.setShowtimeId(rs.getInt("showtime_id"));
                t.setSeatId(rs.getInt("seat_id"));
                t.setUserId(rs.getInt("user_id"));
                t.setBookingTime(rs.getTimestamp("booking_time"));
                t.setStatus(rs.getString("status"));
                list.add(t);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    public Ticket getTicketById(int ticketId) {
        Ticket ticket = null;
        String sql = "SELECT * FROM tickets WHERE id = ?";

        try (Connection conn = DBconnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, ticketId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                ticket = new Ticket();
                ticket.setId(rs.getInt("id"));
                ticket.setShowtimeId(rs.getInt("showtime_id"));
                ticket.setSeatId(rs.getInt("seat_id"));
                ticket.setUserId(rs.getInt("user_id"));
                ticket.setBookingTime(rs.getTimestamp("booking_time"));
                ticket.setStatus(rs.getString("status"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return ticket;
    }
    // Thêm vé mới
    public boolean addTicket(Ticket ticket) {
        String sql = "INSERT INTO tickets (showtime_id, seat_id, user_id, status) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, ticket.getShowtimeId());
            ps.setInt(2, ticket.getSeatId());
            ps.setInt(3, ticket.getUserId());
            ps.setString(4, ticket.getStatus());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // Cập nhật trạng thái vé
    public boolean updateTicketStatus(int ticketId, String status) {
        String sql = "UPDATE tickets SET status = ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, ticketId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // Xóa vé
    public boolean deleteTicket(int id) {
        String sql = "DELETE FROM tickets WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public BigDecimal getSeatPriceByTicketId(int ticketId) {
    String sql = "SELECT s.price FROM tickets t "
               + "JOIN seats s ON t.seat_id = s.id "
               + "WHERE t.id = ?";
    try (Connection conn = DBconnect.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, ticketId);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return rs.getBigDecimal("price");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
    return BigDecimal.ZERO; // Nếu lỗi hoặc không có dữ liệu
}
// Lấy danh sách vé theo nhóm mỗi lần đặt (gộp nhiều ghế thành 1 lần giao dịch)
public List<TicketGroup> getGroupedTicketsByUserId(int userId) {
    List<TicketGroup> list = new ArrayList<>();
    String sql = "SELECT t.showtime_id, t.booking_time, t.status, " +
                 "GROUP_CONCAT(t.seat_id ORDER BY t.seat_id) AS seat_ids, " +
                 "SUM(s.price) AS total_price " +
                 "FROM tickets t " +
                 "JOIN seats s ON t.seat_id = s.id " +
                 "WHERE t.user_id = ? " +
                 "GROUP BY t.showtime_id, t.booking_time, t.status " +
                 "ORDER BY t.booking_time DESC";

    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, userId);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            TicketGroup tg = new TicketGroup();
            tg.setShowtimeId(rs.getInt("showtime_id"));
            tg.setBookingTime(rs.getTimestamp("booking_time"));
            tg.setStatus(rs.getString("status"));
            tg.setSeatIds(rs.getString("seat_ids")); // "3,5,7"
            tg.setTotalPrice(rs.getDouble("total_price"));
            list.add(tg);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
}


}

