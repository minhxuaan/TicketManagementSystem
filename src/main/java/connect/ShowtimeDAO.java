/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ShowtimeDAO {
    private Connection conn;

    public ShowtimeDAO() {
        conn = DBconnect.getConnection();
    }
    
    
    public List<Showtime> getAllShowtimes() {
    List<Showtime> list = new ArrayList<>();
    String sql = "SELECT * FROM showtime ORDER BY start_time ASC";
    try (PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            Showtime st = new Showtime();
            st.setId(rs.getInt("id"));
            st.setMovieId(rs.getInt("movie_id"));
            st.setRoomId(rs.getInt("room_id"));
            st.setStartTime(rs.getTimestamp("start_time"));
            list.add(st);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
}
     public Showtime getShowtimeById(int id) {
    String sql = "SELECT * FROM showtime WHERE id = ?";
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            Showtime st = new Showtime();
            st.setId(rs.getInt("id"));
            st.setMovieId(rs.getInt("movie_id"));
            st.setRoomId(rs.getInt("room_id"));
            st.setStartTime(rs.getTimestamp("start_time"));
            return st;
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return null;
}



    public List<Showtime> getShowtimesByMovieId(int movieId) {
        List<Showtime> list = new ArrayList<>();
        String sql = "SELECT * FROM showtime WHERE movie_id = ? ORDER BY start_time";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, movieId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Showtime st = new Showtime();
                st.setId(rs.getInt("id"));
                st.setMovieId(rs.getInt("movie_id"));
                st.setRoomId(rs.getInt("room_id"));
                st.setStartTime(rs.getTimestamp("start_time"));
                list.add(st);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    
    // Lấy danh sách các giờ chiếu duy nhất (để hiển thị lựa chọn)
public List<String> getDistinctStartTimes() {
    List<String> times = new ArrayList<>();
    String sql = "SELECT DISTINCT DATE_FORMAT(start_time, '%Y-%m-%d %H:%i:%s') AS time_str FROM showtime ORDER BY start_time";
    try (PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
            times.add(rs.getString("time_str"));
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return times;
}

// Lấy danh sách showtime theo giờ chiếu cụ thể
public List<Showtime> getShowtimesByTime(String timeStr) {
    List<Showtime> list = new ArrayList<>();
    String sql = "SELECT * FROM showtime WHERE DATE_FORMAT(start_time, '%Y-%m-%d %H:%i:%s') = ? ORDER BY movie_id";
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, timeStr);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Showtime st = new Showtime();
            st.setId(rs.getInt("id"));
            st.setMovieId(rs.getInt("movie_id"));
            st.setRoomId(rs.getInt("room_id"));
            st.setStartTime(rs.getTimestamp("start_time"));
            list.add(st);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
}
    public List<Showtime> getShowtimesByCondition(String condition) {
    List<Showtime> list = new ArrayList<>();
    String sql = "SELECT * FROM showtime WHERE " + condition + " ORDER BY start_time";
    try (PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
            Showtime st = new Showtime();
            st.setId(rs.getInt("id"));
            st.setMovieId(rs.getInt("movie_id"));
            st.setRoomId(rs.getInt("room_id"));
            st.setStartTime(rs.getTimestamp("start_time"));
            list.add(st);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
}
public boolean addShowtime(Showtime s) {
    String sql = "INSERT INTO showtime (movie_id, room_id, start_time) VALUES (?, ?, ?)";
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, s.getMovieId());
        ps.setInt(2, s.getRoomId());
        ps.setTimestamp(3, s.getStartTime());
        return ps.executeUpdate() > 0;
    } catch (Exception e) {
        e.printStackTrace();
    }
    return false;
}


}

