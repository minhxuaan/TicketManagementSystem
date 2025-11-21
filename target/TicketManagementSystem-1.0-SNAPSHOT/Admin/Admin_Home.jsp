<%-- 
    Document   : Admin_Home
    Created on : Nov 13, 2025, 10:55:26 AM
    Author     : Admin
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.google.gson.Gson"%>
<%@page import="java.util.List"%>
<%@page import="java.util.Map"%>
<%@page import="connect.User"%>

<%
    double totalRevenue = (double) request.getAttribute("totalRevenue");
    int totalUsers = (int) request.getAttribute("userCount");
    int totalMovies = (int) request.getAttribute("movieCount");
    int totalTickets = (int) request.getAttribute("ticketCount");
    Map<String, Double> revenueByMonth = (Map<String, Double>) request.getAttribute("revenueByMonth");
    List<Map<String,Object>> topMovies = (List<Map<String,Object>>) request.getAttribute("topMovies");

    // Chuyển dữ liệu sang JSON
    Gson gson = new Gson();
    String revenueByMonthJson = gson.toJson(revenueByMonth);
    String topMoviesJson = gson.toJson(topMovies);
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/Admin_Home.css">
</head>
<body>
    <%@ include file="side-bar.jsp" %>

    <!-- Main Content -->
    <div class="content">
        <h2 style="margin-bottom: 30px;">Dashboard Overview</h2>

        <!-- Stats Cards -->
        <div class="cards">
            <div class="card bg-success">
                <h5>Total Revenue</h5>
                <h3><%= String.format("%,.0f", totalRevenue) %></h3>
            </div>
            <div class="card bg-primary">
                <h5>Total Users</h5>
                <h3><%= totalUsers %></h3>
            </div>
            <div class="card bg-warning">
                <h5>Total Movies</h5>
                <h3><%= totalMovies %></h3>
            </div>
            <div class="card bg-danger">
                <h5>Tickets Sold</h5>
                <h3><%= totalTickets %></h3>
            </div>
        </div>

        <!-- Charts -->
        <div class="chart-container">
            <div class="chart-card">
                <h4>Monthly Revenue</h4>
                <canvas id="revenueChart" height="200"></canvas>
            </div>
            <div class="chart-card">
                <h4>Top 5 Movies Sold</h4>
                <canvas id="topMovieChart" height="200"></canvas>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
    <script>
        // Parse dữ liệu JSON từ server
        const revenueByMonthData = <%= revenueByMonthJson %>;
        const topMoviesData = <%= topMoviesJson %>;

        // Revenue Chart
        const revenueCtx = document.getElementById('revenueChart').getContext('2d');
        new Chart(revenueCtx, {
            type: 'line',
            data: {
                labels: Object.keys(revenueByMonthData),
                datasets: [{
                    label: 'Revenue ',
                    data: Object.values(revenueByMonthData),
                    borderColor: '#007bff',
                    backgroundColor: 'rgba(0,123,255,0.1)',
                    tension: 0.3,
                    fill: true
                }]
            },
            options: { responsive: true, scales: { y: { beginAtZero: true } } }
        });

        // Top Movies Chart
        const topCtx = document.getElementById('topMovieChart').getContext('2d');
        new Chart(topCtx, {
            type: 'bar',
            data: {
                labels: topMoviesData.map(m => m.title),
                datasets: [{
                    label: 'Tickets Sold',
                    data: topMoviesData.map(m => m.sold),
                    backgroundColor: 'rgba(255,99,132,0.6)'
                }]
            },
            options: { responsive: true, scales: { y: { beginAtZero: true } } }
        });
    </script>
</body>
</html>

