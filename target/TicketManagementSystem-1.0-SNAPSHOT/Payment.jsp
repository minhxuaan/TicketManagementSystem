<%-- 
    Document   : Payment
    Created on : Nov 7, 2025, 3:33:41 PM
    Author     : Admin
--%>

<%@page import="java.util.ArrayList"%>
<%@page import="java.util.List"%>
<%@page import="java.util.List"%>
<%@page import="connect.Seat"%>
<%@page import="connect.SeatDAO"%>
<%@page import="connect.Movie"%>
<%@page import="connect.MovieDAO"%>
<%@page import="connect.Showtime"%>
<%@page import="connect.ShowtimeDAO"%>
<%@page import="connect.Ticket"%>
<%@page import="connect.TicketDAO"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    String ticketIdsParam = request.getParameter("ticketIds");
    if (ticketIdsParam == null || ticketIdsParam.isEmpty()) {
        out.println("<h3 style='color:red;'>Không có vé để thanh toán!</h3>");
        return;
    }

    String[] ticketIdArray = ticketIdsParam.split(",");
    TicketDAO ticketDAO = new TicketDAO();
    ShowtimeDAO showtimeDAO = new ShowtimeDAO();
    MovieDAO movieDAO = new MovieDAO();
    SeatDAO seatDAO = new SeatDAO();

    List<Ticket> tickets = new ArrayList<>();
    double totalAmount = 0;

    for (String tidStr : ticketIdArray) {
        int tid = Integer.parseInt(tidStr.trim());
        Ticket ticket = ticketDAO.getTicketById(tid);
        tickets.add(ticket);

        Seat seat = seatDAO.getSeatById(ticket.getSeatId());
        totalAmount += seat.getPrice();
    }
%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Payment</title>
       <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
<body class="bg-light">
<jsp:include page="Header.jsp"/>

<div class="container mt-5 pt-5">
    <div class="card shadow p-4">
        <h2 class="text-center mb-4">Payment confirmation</h2>

        <table class="table table-bordered">
            <thead class="table-dark">
                <tr>
                    <th>Movie</th>
                    <th>Seat</th>
                    <th>Price</th>
                </tr>
            </thead>
            <tbody>
                <%
                    for (Ticket ticket : tickets) {
                        Showtime showtime = showtimeDAO.getShowtimeById(ticket.getShowtimeId());
                        Movie movie = movieDAO.getMovieById(showtime.getMovieId());
                        Seat seat = seatDAO.getSeatById(ticket.getSeatId());
                %>
                <tr>
                    <td><%= movie.getTitle() %></td>
                    <td><%= seat.getSeatNumber() %> (<%= seat.getSeatType() %>)</td>
                    <td><%= String.format("%,.0f", seat.getPrice()) %> VND</td>
                </tr>
                <% } %>
            </tbody>
        </table>

        <h4 class="text-end">Total: <%= String.format("%,.0f", totalAmount) %> VND</h4>

        <form action="<%= request.getContextPath() %>/PaymentServlet" method="post" class="mt-4">
            <input type="hidden" name="ticketIds" value="<%= ticketIdsParam %>">
            <input type="hidden" name="amount" value="<%= totalAmount %>">

            <div class="mb-3">
                <label class="form-label fw-bold">Select payment method:</label>
                <select class="form-select" name="method" required>
                    <option value="CASH">Cash</option>
                    <option value="CREDIT_CARD">Credit card</option>
                    <option value="MOMO">Momo</option>
                    <option value="ZALOPAY">ZaloPay</option>
                </select>
            </div>

            <div class="text-center">
                <button type="submit" class="btn btn-success btn-lg">Payment confirmation</button>
            </div>
        </form>
    </div>
</div>
</body>
</html>
