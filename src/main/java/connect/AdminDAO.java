/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author Admin
 */
public class AdminDAO {
    private Connection conn;

    public AdminDAO() {
        conn = DBconnect.getConnection();
    }

    // Tổng doanh thu (chỉ tính vé đã thanh toán)
public double getTotalRevenue() {
    String sql = """
        SELECT SUM(se.price) AS total
        FROM tickets t
        JOIN seats se ON t.seat_id = se.id
        WHERE t.status = 'PAID'
    """;
    try (PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {
        if (rs.next()) return rs.getDouble("total");
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return 0;
}


    // Tổng số người dùng (không tính admin)
    public int getUserCount() {
        String sql = "SELECT COUNT(*) AS count FROM users WHERE role='USER'";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getInt("count");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    // Tổng số phim
    public int getMovieCount() {
        String sql = "SELECT COUNT(*) AS count FROM movies";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getInt("count");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    // Tổng số vé đã bán
    public int getTicketCount() {
        String sql = "SELECT COUNT(*) AS count FROM tickets WHERE status='PAID'";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getInt("count");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
    
    // Doanh thu theo tháng (6 tháng gần nhất)
public Map<String, Double> getRevenueByMonth() {
    Map<String, Double> revenueMap = new LinkedHashMap<>();
    String sql = """
        SELECT DATE_FORMAT(t.booking_time, '%Y-%m') AS month, 
               SUM(s.price) AS total
        FROM tickets t
        JOIN seats s ON t.seat_id = s.id
        WHERE t.status = 'PAID'
        GROUP BY month
        ORDER BY month DESC
        LIMIT 6
    """;
    try (PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
            revenueMap.put(rs.getString("month"), rs.getDouble("total"));
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return revenueMap;
}

// Top 5 phim có số vé bán nhiều nhất
public List<Map<String, Object>> getTopMovies() {
    List<Map<String, Object>> list = new ArrayList<>();
    String sql = """
        SELECT m.title, COUNT(t.id) AS sold
        FROM tickets t
        JOIN showtime st ON t.showtime_id = st.id
        JOIN movies m ON st.movie_id = m.id
        WHERE t.status = 'PAID'
        GROUP BY m.title
        ORDER BY sold DESC
        LIMIT 5
    """;
    try (PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
            Map<String, Object> row = new HashMap<>();
            row.put("title", rs.getString("title"));
            row.put("sold", rs.getInt("sold"));
            list.add(row);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return list;
}

}

