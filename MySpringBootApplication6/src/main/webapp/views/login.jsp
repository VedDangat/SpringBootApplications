
<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student and Admin Login</title>
</head>
<body>

<h2 style="color:blue">Login Form</h2>

<p style="color:red">${error}</p>

<form action="${pageContext.request.contextPath}/login"
      method="post">

    <label>Enter Username</label>
    <input type="text" name="username" required>
    <br><br>

    <label>Enter Password</label>
    <input type="password" name="password" required>
    <br><br>

    <input type="submit" value="Login">

</form>

<br>
<a href="${pageContext.request.contextPath}/">Back to Home</a>

</body>
</html>
