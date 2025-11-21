<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Sign in</title>
    <link rel="stylesheet" href="css/signIn.css"/>
</head>
<body>
    <div class="signIn-container">
        <h2>Sign in</h2>

        <form action="<%= request.getContextPath() %>/SignIn" method="post">
            <label for="role">You are:</label>
            <select id="role" name="role" autocomplete="organization-title">
                <option value="user">User</option>
                <option value="admin">Admin</option>
            </select>

            <label for="username">Username:</label>
            <input 
                type="text" 
                id="username" 
                name="username" 
                placeholder="Nhập tên tài khoản" 
                required
                autocomplete="username"
            >

            <label for="password">Password:</label>
            <input 
                type="password" 
                id="password" 
                name="password" 
                placeholder="Nhập mật khẩu" 
                required
                autocomplete="current-password"
            >

            <button type="submit" class="btn">Sign in</button>
        </form>

        <div class="signUp-link">
            Don't have an account? <a href="SignUp.jsp">Sign up</a>
        </div>

        <% 
            String error = (String) request.getAttribute("error");
            if (error != null) { 
        %>
            <div class="notify"><%= error %></div>
        <% } %>
    </div>
</body>
</html>
