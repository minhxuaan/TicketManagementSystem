/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Admin
 */
public class MovieDAO {
    private Connection conn;
    public MovieDAO () {
        conn = DBconnect.getConnection();
    }
    //all movie
    public List<Movie> getAllMovies(){
        List<Movie> movies = new ArrayList<>();
        String sql = "SELECT * FROM movies ORDER BY created_at DESC";
        try(PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){
            while(rs.next()){
                Movie m = new Movie();
                m.setId(rs.getInt("id"));
                m.setTitle(rs.getString("title"));
                m.setDescription(rs.getString("description"));
                m.setDuration(rs.getInt("duration"));
                m.setReleaseDate(rs.getDate("release_date"));
                m.setPosterUrl(rs.getString("poster_url"));
                m.setCreateAt(rs.getTimestamp("created_at"));
                movies.add(m);
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
        return movies;
    }
    
    //Get by id
    public Movie getMovieById(int id) {
        String sql = "SELECT * FROM movies WHERE id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Movie m = new Movie();
                m.setId(rs.getInt("id"));
                m.setTitle(rs.getString("title"));
                m.setDescription(rs.getString("description"));
                m.setDuration(rs.getInt("duration"));
                m.setReleaseDate(rs.getDate("release_date"));
                m.setPosterUrl(rs.getString("poster_url"));
                return m;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    //add moive
     public boolean addMovie(Movie movie) {
        String sql = "INSERT INTO movies (title, description, duration, release_date, poster_url) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, movie.getTitle());
            ps.setString(2, movie.getDescription());
            ps.setInt(3, movie.getDuration());
            ps.setDate(4, movie.getReleaseDate());
            ps.setString(5, movie.getPosterUrl());

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
     
     //update moive
         public boolean updateMovie(Movie movie) {
        String sql = "UPDATE movies SET title = ?, description = ?, duration = ?, release_date = ?, poster_url = ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, movie.getTitle());
            ps.setString(2, movie.getDescription());
            ps.setInt(3, movie.getDuration());
            ps.setDate(4, movie.getReleaseDate());
            ps.setString(5, movie.getPosterUrl());
            ps.setInt(6, movie.getId());

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

         //delete movie
    public boolean deleteMovie(int id) {
        String sql = "DELETE FROM movies WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
