
<%@page import="connect.UserDAO"%>
<%@page import="connect.User"%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    // Kiểm tra xem user đã đăng nhập chưa
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("SignIn.jsp");
        return;
    }

    // Lấy lại thông tin mới nhất từ DB (phòng khi user đổi thông tin)
    UserDAO userDAO = new UserDAO();
    User currentUser = userDAO.findByUsername(user.getUsername());
%>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Personal information</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f8f9fa;
        }
        .profile-card {
            max-width: 600px;
            margin: 50px auto;
            background: white;
            border-radius: 12px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
            padding: 30px;
        }
        .profile-header {
            text-align: center;
            margin-bottom: 25px;
        }
        .profile-header h2 {
            font-weight: bold;
        }
        .info-label {
            font-weight: 600;
            color: #555;
        }
        .divider {
            border-top: 2px solid #e9ecef;
            margin: 15px 0;
        }
    </style>
</head>
<body>

<jsp:include page="Header.jsp" />

<div class="container">
    <div class="profile-card">
        <div class="profile-header">
            <img src="https://cdn-icons-png.flaticon.com/512/149/149071.png" 
                 alt="User Avatar" width="100" class="mb-3 rounded-circle">
            <h2><%= currentUser.getFullName() != null ? currentUser.getFullName() : currentUser.getUsername() %></h2>
            <p class="text-muted mb-1">Account: <strong><%= currentUser.getUsername() %></strong></p>
            <span class="badge bg-primary"><%= currentUser.getRole() %></span>
        </div>

        <div class="divider"></div>

        <div class="mb-3">
            <span class="info-label">Email:</span><br>
            <span><%= currentUser.getEmail() %></span>
        </div>

        <div class="mb-3">
            <span class="info-label">Name:</span><br>
            <span><%= currentUser.getFullName() != null ? currentUser.getFullName() : "Chưa cập nhật" %></span>
        </div>

        <div class="mb-3">
            <span class="info-label">Account creation date:</span><br>
            <span><%= new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm").format(currentUser.getCreateAt()) %></span>
        </div>

        <div class="divider"></div>

        <div class="text-center">
            <a href="EditProfile.jsp" class="btn btn-warning">✏️ Update information</a>
            <a href="SignOut" class="btn btn-outline-danger">Sign out</a>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
