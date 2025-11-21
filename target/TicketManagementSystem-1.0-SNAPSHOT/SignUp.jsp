<%-- 
    Document   : DangKy
    Created on : Sep 25, 2025, 2:13:25 PM
    Author     : Admin
--%>



<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
         <link rel="stylesheet" href="css/SignUp.css"/>
        <title>Sign up </title>
    </head>

<body>
    <div class="SignUp-container">
        <h2>Sign up</h2>
        <form action="#" method="post">
            <label for="fullName">Name:</label>
            <input type="text" name="fullName" required>

            <label for="username">Username:</label>
            <input type="text" name="username" required>

            <label for="password">Password:</label>
            <input type="password" name="password" required>

            <input type="submit" value="Sign up">
        </form>

        <div class="error">
            <%= request.getAttribute("error") != null ? request.getAttribute("error") : "" %>
        </div>
        <div class="message">
            <%= request.getAttribute("message") != null ? request.getAttribute("message") : "" %>
        </div>

        <div class="signIn-link">
            Do you have account ? <a href="SignIn.jsp">Sign in</a>
        </div>
    </div>
</body>

</html>

