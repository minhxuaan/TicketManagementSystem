
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="connect.Movie"%>
<%@page import="connect.Showtime"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.List"%>
<%@page import="connect.MovieDAO"%>
<%@page import="connect.ShowtimeDAO"%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    String time = request.getParameter("time");
    ShowtimeDAO showtimeDAO = new ShowtimeDAO();
    MovieDAO movieDAO = new MovieDAO();
    List<Showtime> showtimes = new ArrayList<>();

    if (time != null && !time.isEmpty()) {
        String sqlCondition = "";
        if (time.equals("morning")) {
            sqlCondition = "HOUR(start_time) BETWEEN 6 AND 11";
        } else if (time.equals("afternoon")) {
            sqlCondition = "HOUR(start_time) BETWEEN 12 AND 17";
        } else if (time.equals("evening")) {
            sqlCondition = "HOUR(start_time) BETWEEN 18 AND 23";
        }
        showtimes = showtimeDAO.getShowtimesByCondition(sqlCondition);
    }
%>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Select show time</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f8f9fa;
        }
        .movie-card img {
        width: 100%;
        height: 80%;
        object-fit: cover;
        object-position: center;
        display: block;
        }
        .movie-card {
            transition: transform 0.2s ease, box-shadow 0.2s ease;
        }
        .movie-card:hover {
            transform: translateY(-3px);
            box-shadow: 0 4px 12px rgba(0,0,0,0.15);
        }
    </style>
</head>
<body>

    <jsp:include page="Header.jsp" />

    <div class="container my-5">
        <div class="text-center mb-4">
            <h2 class="fw-bold mb-3">🎬 Select show time</h2>
            <form action="Showtime.jsp" method="get" class="d-flex justify-content-center gap-2">
                <select name="time" class="form-select w-auto">
                    <option value="">-- Select time --</option>
                    <option value="morning" <%= "morning".equals(time) ? "selected" : "" %>>Morning (06:00 - 11:59)</option>
                    <option value="afternoon" <%= "afternoon".equals(time) ? "selected" : "" %>>Afternoon (12:00 - 17:59)</option>
                    <option value="evening" <%= "evening".equals(time) ? "selected" : "" %>>Evening (18:00 - 23:59)</option>
                </select>
                <button type="submit" class="btn btn-primary">Watch a movie</button>
            </form>
        </div>

        <%
            if (time != null && !time.isEmpty()) {
                if (showtimes.isEmpty()) {
        %>
                    <div class="alert alert-warning text-center">
                        There are no movies in this time slot
                    </div>
        <%
                } else {
        %>
                    <h4 class="text-center mb-4">Movie schedule 
                        <span class="text-primary"><%= time %></span>
                    </h4>
                    <div class="row g-4">
        <%
                    for (Showtime st : showtimes) {
                        Movie m = movieDAO.getMovieById(st.getMovieId());
                        if (m != null) {
        %>
                        <div class="col-12 col-sm-6 col-md-4 col-lg-3">
                            <div class="card movie-card h-100 border-0 shadow-sm">
                                <img src="img/<%= m.getPosterUrl() %>" class="card-img-top" alt="<%= m.getTitle() %>">
                                <div class="card-body text-center">
                                    <h5 class="card-title fw-semibold"><%= m.getTitle() %></h5>
                                    <p class="card-text small mb-1">Room <strong><%= st.getRoomId() %></strong></p>
                                    <p class="card-text small mb-1">Showtime: <%= new SimpleDateFormat("HH:mm").format(st.getStartTime()) %></p>
                                    <a href="MovieDetail.jsp?id=<%= m.getId() %>&showtimeId=<%= st.getId() %>" 
                                       class="btn btn-outline-primary btn-sm">
                                        Choose movie
                                    </a>
                                </div>
                            </div>
                        </div>
        <%
                        }
                    } // end for
        %>
                    </div>
        <%
                } // end else
            } // end if time
        %>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
