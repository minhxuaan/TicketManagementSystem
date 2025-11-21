
<%@page import="java.util.ArrayList"%>
<%@page import="connect.TicketGroup"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="connect.Seat"%>
<%@page import="connect.Movie"%>
<%@page import="connect.Showtime"%>
<%@page import="connect.Ticket"%>
<%@page import="java.util.List"%>
<%@page import="connect.SeatDAO"%>
<%@page import="connect.MovieDAO"%>
<%@page import="connect.ShowtimeDAO"%>
<%@page import="connect.TicketDAO"%>
<%@page import="connect.User"%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    // Kiểm tra đăng nhập
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("SignIn.jsp");
        return;
    }

    TicketDAO ticketDAO = new TicketDAO();
    ShowtimeDAO showtimeDAO = new ShowtimeDAO();
    MovieDAO movieDAO = new MovieDAO();
    SeatDAO seatDAO = new SeatDAO();

     List<TicketGroup> tickets = ticketDAO.getGroupedTicketsByUserId(user.getId());
%>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>My ticket</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f8f9fa;
        }
        .ticket-card {
            transition: transform 0.2s ease, box-shadow 0.2s ease;
        }
        .ticket-card:hover {
            transform: translateY(-3px);
            box-shadow: 0 4px 10px rgba(0,0,0,0.15);
        }
        .status-badge {
            font-size: 0.85rem;
            padding: 4px 8px;
            border-radius: 8px;
        }
        .status-BOOKED { background-color: #ffc107; color: #212529; }
        .status-PAID { background-color: #28a745; color: white; }
        .status-CANCELLED { background-color: #dc3545; color: white; }
    </style>
</head>
<body>

<jsp:include page="Header.jsp" />

<div class="container my-5">
    <h2 class="fw-bold text-center mb-4">🎟 My ticket</h2>

    <%
        if (tickets == null || tickets.isEmpty()) {
    %>
        <div class="alert alert-info text-center">You have not booked any tickets yet</div>
    <%
        } else {
    %>

    <div class="row g-4">
        <%
            for (TicketGroup t : tickets) {
                Showtime st = showtimeDAO.getShowtimeById(t.getShowtimeId());
                Movie m = movieDAO.getMovieById(st.getMovieId());

                // Lấy danh sách seatNumber
                List<String> seatNumbers = new ArrayList<>();
                if (t.getSeatIds() != null && !t.getSeatIds().isEmpty()) {
                    String[] seatIds = t.getSeatIds().split(",");
                    for (String idStr : seatIds) {
                        idStr = idStr.trim();
                        if (idStr.isEmpty()) continue;
                        try {
                            Seat seat = seatDAO.getSeatById(Integer.parseInt(idStr));
                            if (seat != null) seatNumbers.add(seat.getSeatNumber());
                        } catch (NumberFormatException e) {
                            continue;
                        }
                    }
                }
        %>

        <div class="col-12 col-md-6 col-lg-4">
            <div class="card ticket-card h-100 border-0 shadow-sm">
                <div class="card-body">
                    <h5 class="card-title fw-semibold"><%= m.getTitle() %></h5>

                    <p class="card-text mb-1"><strong>Room:</strong> <%= st.getRoomId() %></p>

                    <p class="card-text mb-1"><strong>Seats:</strong>
                        <% for (String sn : seatNumbers) { %>
                            <span class="seat-tag"><%= sn %></span>
                        <% } %>
                    </p>

                    <p class="card-text mb-1"><strong>Showtime:</strong>
                        <%= new SimpleDateFormat("dd/MM/yyyy HH:mm").format(st.getStartTime()) %>
                    </p>

                    <p class="card-text mb-1"><strong>Total Price:</strong>
                        <%= String.format("%,.0f", t.getTotalPrice()) %> VNĐ
                    </p>

                    <p class="card-text text-muted small mb-2">
                        <i>Booked at: <%= new SimpleDateFormat("dd/MM/yyyy HH:mm").format(t.getBookingTime()) %></i>
                    </p>

                    <span class="status-badge status-<%= t.getStatus() %>"><%= t.getStatus() %></span>
                </div>
            </div>
        </div>

        <%
            } // end for TicketGroup
        %>
    </div>

    <%
        } // end else
    %>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
