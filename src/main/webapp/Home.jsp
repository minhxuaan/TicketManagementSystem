<%@ page import="connect.MovieDAO" %>
<%@ page import="connect.Movie" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    MovieDAO movieDAO = new MovieDAO();
    List<Movie> movieList = movieDAO.getAllMovies();
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Home | Movie Ticket System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="css/home.css"/>
</head>
<body>
    <jsp:include page="Header.jsp" />
    <div class="main-content container">
        <h2 class="text-center fw-bold">🎬 Now Showing</h2>

        <% if (movieList == null || movieList.isEmpty()) { %>
            <div class="text-center text-muted">
                <p>No movies available at the moment.</p>
            </div>
        <% } else { %>
<div class="row">
    <% for (Movie m : movieList) { %>
        <div class="col-md-3 mb-4">
            <div class="card h-100 shadow-sm border-0">
                <div class="poster-container">
                    <img src="img/<%= m.getPosterUrl() %>"  
                         alt="<%= m.getTitle() %>" 
                         class="card-img-top poster-img">
                </div>
                <div class="card-body d-flex flex-column">
                    <h5 class="card-title"><%= m.getTitle() %></h5>
                    <p class="card-text text-truncate"><%= m.getDescription() %></p>
                    <div class="mt-auto">
                        <a href="MovieDetail.jsp?id=<%= m.getId() %>" class="btn btn-danger w-100">
                            View Details
                        </a>
                    </div>
                </div>
            </div>
        </div>
    <% } %>
</div>


        <% } %>
    </div>
</body>
</html>
