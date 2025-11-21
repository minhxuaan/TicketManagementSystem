
<%@page import="connect.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<link rel="stylesheet" href="css/header.css"/>
<div class="fixed-header">
    <div class="navbar">
        <a href="Home.jsp">Home</a>
        <a href="Showtime.jsp">ShowTime</a>
        <a href="MyTickets.jsp">My Tickets</a>
        <a href="Profile.jsp">Profile</a>
        <%
            User u = (User) session.getAttribute("user");
            if (u == null) {
        %>
            <a href="SignIn.jsp">Sign In</a>
        <%
            } else {
        %>
            <a href="SignOut">Sign Out</a>
        <%
            }
        %>
    </div>
    <div class="search-container" >
        <form action="Sv_searchProduct" method="get">
            <input type="text" name="query" class="search-bar" placeholder="Search">

        </form>
    </div>
</div>

<script>
    window.addEventListener("load", function() {
        const header = document.querySelector(".fixed-header");
        if (header) {
            document.body.style.paddingTop = header.offsetHeight + "px";
        }
    });
</script>
