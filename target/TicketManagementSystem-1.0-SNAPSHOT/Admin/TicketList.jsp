<%-- 
    Document   : TicketList
    Created on : Nov 20, 2025, 1:32:48 PM
    Author     : Admin
--%>

<%@page import="connect.Seat"%>
<%@page import="connect.Movie"%>
<%@page import="connect.Room"%>
<%@page import="connect.Showtime"%>
<%@page import="connect.User"%>
<%@page import="connect.RoomDAO"%>
<%@page import="connect.MovieDAO"%>
<%@page import="connect.SeatDAO"%>
<%@page import="connect.ShowtimeDAO"%>
<%@page import="connect.UserDAO"%>
<%@page import="connect.Ticket"%>
<%@page import="java.util.List"%>
<%@page import="connect.TicketDAO"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Manager Ticket</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
  <body>
<jsp:include page="side-bar.jsp" />

<div class="content">
    <div class="container mt-4">
        <h2 class="mb-3">🎟 Ticket Management</h2>

        <table class="table table-bordered table-striped table-hover">
            <thead class="table-dark">
                <tr class="text-center">
                    <th>User</th>
                    <th>Movie</th>
                    <th>Room</th>
                    <th>Seat</th>
                    <th>Showtime</th>
                    <th>Price</th>
                    <th>Status</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <%
                    TicketDAO ticketDAO = new TicketDAO();
                    UserDAO userDAO = new UserDAO();
                    ShowtimeDAO showtimeDAO = new ShowtimeDAO();
                    RoomDAO roomDAO = new RoomDAO();
                    SeatDAO seatDAO = new SeatDAO();
                    MovieDAO movieDAO = new MovieDAO();

                    List<Ticket> tickets = ticketDAO.getAllTickets();
                    for (Ticket t : tickets) {
                        User user = userDAO.findById(t.getUserId());
                        String username = user != null ? user.getUsername() : "";

                        Showtime showtimeObj = showtimeDAO.getShowtimeById(t.getShowtimeId());
                        String showtimeStr = showtimeObj != null ? showtimeObj.getStartTime().toString() : "";

                        Room room = showtimeObj != null ? roomDAO.getRoomById(showtimeObj.getRoomId()) : null;
                        String roomName = room != null ? room.getName() : "";

                        Movie movie = showtimeObj != null ? movieDAO.getMovieById(showtimeObj.getMovieId()) : null;
                        String movieTitle = movie != null ? movie.getTitle() : "";

                        Seat seat = seatDAO.getSeatById(t.getSeatId());
                        String seatNumber = seat != null ? seat.getSeatNumber() : "";

                        java.math.BigDecimal price = ticketDAO.getSeatPriceByTicketId(t.getId());
                %>
                <tr class="text-center">
                    <td><%= username %></td>
                    <td><%= movieTitle %></td>
                    <td><%= roomName %></td>
                    <td><%= seatNumber %></td>
                    <td><%= showtimeStr %></td>
                    <td><%= price %></td>
                    <td><%= t.getStatus() %></td>
                    <td>
                        <button class="btn btn-warning btn-sm" data-bs-toggle="modal"
                            data-bs-target="#editTicketModal<%= t.getId() %>">Edit</button>
                        <a href="DeleteTicketServlet?id=<%= t.getId() %>" class="btn btn-danger btn-sm"
                            onclick="return confirm('Are you sure?')">Delete</a>
                    </td>
                </tr>

                <!-- EDIT TICKET MODAL -->
                <div class="modal fade" id="editTicketModal<%= t.getId() %>" tabindex="-1">
                    <div class="modal-dialog">
                        <div class="modal-content">
                            <form action="EditTicketServlet" method="post">
                                <div class="modal-header">
                                    <h5 class="modal-title">Edit Ticket</h5>
                                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                                </div>
                                <div class="modal-body">
                                    <input type="hidden" name="id" value="<%= t.getId() %>">
                                    <label>Status</label>
                                    <select name="status" class="form-control" required>
                                        <option value="BOOKED" <%= t.getStatus().equals("BOOKED") ? "selected" : "" %>>BOOKED</option>
                                        <option value="PAID" <%= t.getStatus().equals("PAID") ? "selected" : "" %>>PAID</option>
                                        <option value="CANCELLED" <%= t.getStatus().equals("CANCELLED") ? "selected" : "" %>>CANCELLED</option>
                                    </select>
                                </div>
                                <div class="modal-footer">
                                    <button type="submit" class="btn btn-warning">Update</button>
                                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                                </div>
                            </form>
                        </div>
                    </div>
                </div>

                <% } %>
            </tbody>
        </table>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>


</html>
