<%@page import="connect.User"%>
<%@ page import="connect.ShowtimeDAO" %>
<%@ page import="connect.Showtime" %>
<%@ page import="connect.MovieDAO" %>
<%@ page import="connect.Movie" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    User u = (User) session.getAttribute("user");
    if (u == null) {
        // Lưu lại trang hiện tại để redirect sau khi login
        String currentURL = request.getRequestURI();
        String queryString = request.getQueryString();
        if (queryString != null) {
            currentURL += "?" + queryString;
        }
        session.setAttribute("redirectAfterLogin", currentURL);

        // Chuyển hướng sang trang login
        response.sendRedirect("SignIn.jsp");
        return;
    }

    String movieIdParam = request.getParameter("movieId");
    Movie movie = null;
    List<Showtime> showtimes = null;

    if (movieIdParam != null) {
        try {
            int movieId = Integer.parseInt(movieIdParam);
            MovieDAO movieDAO = new MovieDAO();
            movie = movieDAO.getMovieById(movieId);

            ShowtimeDAO showtimeDAO = new ShowtimeDAO();
            showtimes = showtimeDAO.getShowtimesByMovieId(movieId);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Book Tickets | Movie Ticket System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

    <jsp:include page="Header.jsp" />

    <div class="container mt-5 pt-5">
        <% if (movie == null) { %>
            <div class="alert alert-danger text-center">
                <h4>Movie not found.</h4>
                <a href="Home.jsp" class="btn btn-primary mt-3">Back to Home</a>
            </div>
        <% } else { %>
            <div class="text-center mb-5">
                <h2 class="fw-bold">🎟️ Book Tickets for "<%= movie.getTitle() %>"</h2>
                <p class="text-muted">Choose your preferred showtime below</p>
            </div>

            <% if (showtimes == null || showtimes.isEmpty()) { %>
                <div class="alert alert-warning text-center">
                    <p>No showtimes available for this movie.</p>
                </div>
            <% } else { %>
                <table class="table table-bordered table-striped text-center align-middle">
                    <thead class="table-danger">
                        <tr>
                            <th>Room </th>
                            <th>Start Time</th>
                            <th>Action</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% for (Showtime st : showtimes) { %>
                            <tr>
                              
                                <td><%= st.getRoomId() %></td>
                                <td><%= st.getStartTime() %></td>
                                <td>
                                    <a href="SelectSeats.jsp?showtimeId=<%= st.getId() %>&movieId=<%= movie.getId() %>" 
                                       class="btn btn-danger btn-sm">
                                        Select Seats
                                    </a>
                                </td>
                            </tr>
                        <% } %>
                    </tbody>
                </table>
            <% } %>
        <% } %>
    </div>

</body>
</html>
