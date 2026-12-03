
<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Dashboard</title>
</head>
<body>

<h1 style="color:green">Login Successful!</h1>

<h2>Welcome, ${student.name}!</h2>

<h3>Your Details</h3>

<p>Roll Number: ${student.rollno}</p>
<p>Name: ${student.name}</p>
<p>Mobile Number: ${student.mobno}</p>
<p>Username: ${student.username}</p>

<br>

<a href="${pageContext.request.contextPath}/logout">Logout</a>

</body>
</html>
