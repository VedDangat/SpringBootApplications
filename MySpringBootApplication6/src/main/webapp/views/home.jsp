
<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Management System</title>
</head>
<body>

<h1>Welcome to Student Management System</h1>

<h3>Please select an option</h3>

<form action="${pageContext.request.contextPath}/openreg" method="get">
    <input type="submit" value="Register">
</form>

<br>

<form action="${pageContext.request.contextPath}/openlogin" method="get">
    <input type="submit" value="Login">
</form>

</body>
</html>
