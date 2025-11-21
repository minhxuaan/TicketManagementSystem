<%-- 
    Document   : movie-list
    Created on : Nov 19, 2025, 10:19:39 PM
    Author     : Admin
--%>

<%@page import="connect.Room"%>
<%@page import="connect.RoomDAO"%>
<%@page import="connect.Movie"%>
<%@page import="java.util.List"%>
<%@page import="connect.MovieDAO"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
        <title>Manage Movies</title>
    </head>
   <body>
<jsp:include page="side-bar.jsp" />

<div class="content">
    <div class="container mt-4">
        <h2>Movie Management</h2>

        <!-- Add Movie Button -->
        <button class="btn btn-primary mb-3" data-bs-toggle="modal" data-bs-target="#addMovieModal">
            + Add Movie
        </button>

        <!-- Movie Table -->
        <table class="table table-bordered table-striped">
            <thead>
                <tr>
                    <th>Poster</th>
                    <th>Title</th>
                    <th>Duration</th>
                    <th>Release Date</th>
                    <th>Description</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
            <%
                MovieDAO dao = new MovieDAO();
                List<Movie> list = dao.getAllMovies();
                for (Movie m : list) {
            %>
                <tr>
                    <td><img src="img/<%= m.getPosterUrl() %>" width="70" height="90"></td>
                    <td><%= m.getTitle() %></td>
                    <td><%= m.getDuration() %> min</td>
                    <td><%= m.getReleaseDate() %></td>
                    <td><%= m.getDescription() %></td>
                    <td>
                        <!-- Edit Movie -->
                        <button class="btn btn-warning btn-sm" data-bs-toggle="modal"
                                data-bs-target="#editMovieModal<%= m.getId() %>">Edit</button>

                        <!-- Delete Movie -->
                        <a href="<%= request.getContextPath() %>/DeleteMovieServlet?id=<%= m.getId() %>"
                           class="btn btn-danger btn-sm"
                           onclick="return confirm('Are you sure?')">Delete</a>

                        <!-- Add Showtime -->
                        <button class="btn btn-success btn-sm" data-bs-toggle="modal"
                                data-bs-target="#addShowtimeModal<%= m.getId() %>">Add Showtime</button>
                    </td>
                </tr>

                <!-- EDIT MOVIE MODAL -->
                <div class="modal fade" id="editMovieModal<%= m.getId() %>" tabindex="-1">
                    <div class="modal-dialog">
                        <div class="modal-content">
                            <form action="<%= request.getContextPath() %>/EditMovieServlet"
                                  method="post" enctype="multipart/form-data">
                                <div class="modal-header">
                                    <h5 class="modal-title">Edit Movie</h5>
                                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                                </div>
                                <div class="modal-body">
                                    <input type="hidden" name="id" value="<%= m.getId() %>">
                                    <input type="text" name="title" class="form-control mb-2"
                                           value="<%= m.getTitle() %>" required>
                                    <textarea name="description" class="form-control mb-2" required><%= m.getDescription() %></textarea>
                                    <input type="number" name="duration" class="form-control mb-2"
                                           value="<%= m.getDuration() %>" required>
                                    <input type="date" name="releaseDate" class="form-control mb-2"
                                           value="<%= m.getReleaseDate() %>" required>
                                    <label>Current Poster: <%= m.getPosterUrl() %></label>
                                    <input type="file" name="posterFile" class="form-control mb-2">
                                    <input type="hidden" name="oldPosterUrl" value="<%= m.getPosterUrl() %>">
                                </div>
                                <div class="modal-footer">
                                    <button type="submit" class="btn btn-warning">Update</button>
                                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                                </div>
                            </form>
                        </div>
                    </div>
                </div>

                <!-- ADD SHOWTIME MODAL -->
                <div class="modal fade" id="addShowtimeModal<%= m.getId() %>" tabindex="-1">
                    <div class="modal-dialog">
                        <div class="modal-content">
                            <form action="<%= request.getContextPath() %>/AddShowtimeServlet" method="post">
                                <div class="modal-header">
                                    <h5 class="modal-title">Add Showtime for "<%= m.getTitle() %>"</h5>
                                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                                </div>
                                <div class="modal-body">
                                    <input type="hidden" name="movie_id" value="<%= m.getId() %>">

                                    <label>Room</label>
                                    <select name="room_id" class="form-control" required>
                                        <%
                                            RoomDAO roomDAO = new RoomDAO();
                                            List<Room> rooms = roomDAO.getAllRooms();
                                            for (Room r : rooms) {
                                        %>
                                            <option value="<%= r.getId() %>"><%= r.getName() %></option>
                                        <%
                                            }
                                        %>
                                    </select>

                                    <label>Start Time</label>
                                    <input type="datetime-local" name="start_time" class="form-control" required>
                                </div>
                                <div class="modal-footer">
                                    <button type="submit" class="btn btn-success">Add</button>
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

<!-- ADD MOVIE MODAL -->
<div class="modal fade" id="addMovieModal" tabindex="-1">
    <div class="modal-dialog">
        <div class="modal-content">
            <form action="<%= request.getContextPath() %>/AddMovieServlet"
                  method="post" enctype="multipart/form-data">
                <div class="modal-header">
                    <h5 class="modal-title">Add New Movie</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body">
                    <input type="text" name="title" class="form-control mb-2" placeholder="Title" required>
                    <textarea name="description" class="form-control mb-2" placeholder="Description" required></textarea>
                    <input type="number" name="duration" class="form-control mb-2" placeholder="Duration (min)" required>
                    <input type="date" name="releaseDate" class="form-control mb-2" required>
                    <input type="file" name="posterFile" class="form-control mb-2" required>
                </div>
                <div class="modal-footer">
                    <button type="submit" class="btn btn-success">Save</button>
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                </div>
            </form>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>


</html>
