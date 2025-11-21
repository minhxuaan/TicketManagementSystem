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
import java.util.List;

/**
 *
 * @author Admin
 */
public class UserDAO {
    private Connection conn;
    
    public UserDAO(){
        conn = DBconnect.getConnection();
        
    }
    // Thêm user mới
    public boolean register(User user) {
        String sql = "INSERT INTO users(username, password, email, full_name, role) VALUES (?, ?, ?, ?, ?)";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword()); // nhớ là mật khẩu đã băm
            ps.setString(3, user.getEmail());
            ps.setString(4, user.getFullName());
            ps.setString(5, user.getRole());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Tìm user theo username
    public User findByUsername(String username) {
        String sql = "SELECT * FROM users WHERE username = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setEmail(rs.getString("email"));
                user.setFullName(rs.getString("full_name"));
                user.setRole(rs.getString("role"));
                user.setCreateAt(rs.getTimestamp("created_at"));
                return user;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Kiểm tra login
    public User login(String username, String password) {
        User user = findByUsername(username);
        if (user != null) {
            // So sánh password băm
            if (HashPassword.checkPassword(password, user.getPassword())) {
                return user;
            }
        }
        return null;
    }
    public List<User> getAllUsers() {
    List<User> list = new ArrayList<>();
    String sql = "SELECT * FROM users";
    try {
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            User u = new User();
            u.setId(rs.getInt("id"));
            u.setUsername(rs.getString("username"));
            u.setEmail(rs.getString("email"));
            u.setFullName(rs.getString("full_name"));
            u.setRole(rs.getString("role"));
            u.setCreateAt(rs.getTimestamp("created_at"));
            list.add(u);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return list;
}

public boolean deleteUser(int id) {
    String sql = "DELETE FROM users WHERE id=?";
    try {
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        return ps.executeUpdate() > 0;
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return false;
}
// Cập nhật họ tên và email người dùng
public boolean updateUserProfile(int userId, String fullName, String email) {
    String sql = "UPDATE users SET full_name = ?, email = ? WHERE id = ?";
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, fullName);
        ps.setString(2, email);
        ps.setInt(3, userId);
        return ps.executeUpdate() > 0;
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return false;
}
public User findById(int id) {
    String sql = "SELECT * FROM users WHERE id=?";
    try {
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        if(rs.next()){
            User u = new User();
            u.setId(rs.getInt("id"));
            u.setUsername(rs.getString("username"));
            u.setEmail(rs.getString("email"));
            u.setFullName(rs.getString("full_name"));
            u.setRole(rs.getString("role"));
            u.setCreateAt(rs.getTimestamp("created_at"));
            return u;
        }
    } catch (SQLException e) { e.printStackTrace(); }
    return null;
}

public boolean updateRole(int id, String role) {
    String sql = "UPDATE users SET role=? WHERE id=?";
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, role);
        ps.setInt(2, id);
        return ps.executeUpdate() > 0;
    } catch(SQLException e) { e.printStackTrace(); }
    return false;
}
public boolean updateUser(int id, String fullName, String email, String role) {
    String sql = "UPDATE Users SET full_name = ?, email = ?, role = ? WHERE id = ?";
    try (PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, fullName);
        ps.setString(2, email);
        ps.setString(3, role);
        ps.setInt(4, id);

        return ps.executeUpdate() > 0;
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return false;
}

}
