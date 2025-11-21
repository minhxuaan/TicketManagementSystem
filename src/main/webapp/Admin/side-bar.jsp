

<%@page contentType="text/html" pageEncoding="UTF-8"%>


<link rel="stylesheet" href="<%=request.getContextPath()%>/css/side-bar.css"/>
<div class="sidebar">
    <h4>🎬 Admin Panel</h4>
    <a href="AdminDashboardServlet">Dashboard</a>
    <a href="UserListServlet">Users</a>
    <a href="MovieListServlet">Movies</a>
    <a href="TicketListServlet">Tickets</a>
    <a href="SignOut">Logout</a>
</div>
