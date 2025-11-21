
<%@page import="connect.UserDAO"%>
<%@page import="connect.User"%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("Login.jsp");
        return;
    }

    UserDAO userDAO = new UserDAO();
    User currentUser = userDAO.findByUsername(user.getUsername());
%>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Update information</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f8f9fa;
        }
        .edit-card {
            max-width: 500px;
            margin: 50px auto;
            background: white;
            border-radius: 12px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
            padding: 30px;
        }
        .edit-header {
            text-align: center;
            margin-bottom: 25px;
        }
    </style>
</head>
<body>

<jsp:include page="Header.jsp" />

<div class="container">
    <div class="edit-card">
        <div class="edit-header">
            <h3>Update information</h3>
        </div>

        <form action="EditProfileServlet" method="post" accept-charset="UTF-8">
            <div class="mb-3">
                <label class="form-label">Account name:</label>
                <input type="text" class="form-control" value="<%= currentUser.getUsername() %>" disabled>
            </div>

            <div class="mb-3">
                <label class="form-label">Name:</label>
                <input type="text" name="fullName" class="form-control" 
                       value="<%= currentUser.getFullName() != null ? currentUser.getFullName() : "" %>">
            </div>

            <div class="mb-3">
                <label class="form-label">Email:</label>
                <input type="email" name="email" class="form-control" 
                       value="<%= currentUser.getEmail() %>">
            </div>

            <div class="text-center">
                <button type="submit" class="btn btn-success">💾 Save</button>
                <a href="Profile.jsp" class="btn btn-secondary">↩️ Back</a>
            </div>
        </form>
    </div>
</div>

</body>
</html>
