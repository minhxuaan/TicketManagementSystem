/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SeatDAO {
    private Connection conn;

    public SeatDAO() {
        conn = DBconnect.getConnection();
    }

    // Lấy danh sách ghế theo roomId
    public List<Seat> getSeatsByRoomId(int roomId) {
        List<Seat> list = new ArrayList<>();
        String sql = "SELECT * FROM seats WHERE room_id = ? ORDER BY id";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, roomId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Seat s = new Seat();
                s.setId(rs.getInt("id"));
                s.setRoomId(rs.getInt("room_id"));
                s.setSeatNumber(rs.getString("seat_number"));
                s.setSeatType(rs.getString("seat_type"));
                s.setPrice(rs.getDouble("price"));
                list.add(s);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // Lấy ghế theo id
    public Seat getSeatById(int id) {
        String sql = "SELECT * FROM seats WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Seat s = new Seat();
                s.setId(rs.getInt("id"));
                s.setRoomId(rs.getInt("room_id"));
                s.setSeatNumber(rs.getString("seat_number"));
                s.setSeatType(rs.getString("seat_type"));
                s.setPrice(rs.getDouble("price"));
                return s;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // Thêm ghế
    public boolean addSeat(Seat seat) {
        String sql = "INSERT INTO seats (room_id, seat_number, seat_type) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, seat.getRoomId());
            ps.setString(2, seat.getSeatNumber());
            ps.setString(3, seat.getSeatType());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // Cập nhật ghế
    public boolean updateSeat(Seat seat) {
        String sql = "UPDATE seats SET seat_number = ?, seat_type = ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, seat.getSeatNumber());
            ps.setString(2, seat.getSeatType());
            ps.setInt(3, seat.getId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // Xóa ghế
    public boolean deleteSeat(int id) {
        String sql = "DELETE FROM seats WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}

