<%@ page import="connect.MovieDAO" %>
<%@ page import="connect.Movie" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    String idParam = request.getParameter("id");
    Movie movie = null;

    if (idParam != null) {
        try {
            int movieId = Integer.parseInt(idParam);
            MovieDAO movieDAO = new MovieDAO();
            movie = movieDAO.getMovieById(movieId);
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Movie Details | Movie Ticket System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

    <!-- Header -->
    <jsp:include page="Header.jsp" />

    <div class="container mt-5 pt-5">
        <% if (movie == null) { %>
            <div class="alert alert-danger text-center">
                <h4>Movie not found.</h4>
                <a href="Home.jsp" class="btn btn-primary mt-3">Back to Home</a>
            </div>
        <% } else { %>
            <div class="row justify-content-center align-items-start">
                <div class="col-md-4">
                    <img src="img/<%= movie.getPosterUrl() %>" alt="<%= movie.getTitle() %>" class="img-fluid rounded shadow">
                </div>

                <div class="col-md-6">
                    <h2 class="fw-bold mb-3"><%= movie.getTitle() %></h2>
                    <p><strong>Release date:</strong> <%= movie.getReleaseDate() %></p>
                    <p><strong>Duration:</strong> <%= movie.getDuration() %> minutes</p>
                    <p><strong>Description:</strong></p>
                    <p><%= movie.getDescription() %></p>
                    <a href="BookTicket.jsp?movieId=<%= movie.getId() %>" class="btn btn-danger btn-lg mt-3">
                        Book Ticket
                    </a>
                </div>
            </div>
        <% } %>
    </div>

</body>
</html>
