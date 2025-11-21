/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package connect;

import java.sql.Timestamp;

/**
 *
 * @author Admin
 */
public class Ticket {
    private int id;
    private int showtimeId;
    private int seatId;
    private int userId;
    private Timestamp bookingTime;
    private String status;

    public Ticket() {
    }

    public Ticket(int id, int showtimeId, int seatId, int userId, Timestamp bookingTime, String status) {
        this.id = id;
        this.showtimeId = showtimeId;
        this.seatId = seatId;
        this.userId = userId;
        this.bookingTime = bookingTime;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getShowtimeId() {
        return showtimeId;
    }

    public void setShowtimeId(int showtimeId) {
        this.showtimeId = showtimeId;
    }

    public int getSeatId() {
        return seatId;
    }

    public void setSeatId(int seatId) {
        this.seatId = seatId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public Timestamp getBookingTime() {
        return bookingTime;
    }

    public void setBookingTime(Timestamp bookingTime) {
        this.bookingTime = bookingTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
}
