
<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Registration</title>
</head>
<body>

<h2 style="color:red">Student Registration Form</h2>

<p style="color:red">${error}</p>

<form action="${pageContext.request.contextPath}/register"
      method="post">

    <label>Enter Your Roll Number</label>
    <input type="number" name="rollno" required>
    <br><br>

    <label>Enter Your Name</label>
    <input type="text" name="name" required>
    <br><br>

    <label>Enter Mobile Number</label>
    <input type="tel" name="mobno" required>
    <br><br>

    <label>Enter Your Username</label>
    <input type="text" name="username" required>
    <br><br>

    <label>Enter Your Password</label>
    <input type="password" name="password" required>
    <br><br>

    <input type="submit" value="Register">

</form>

<br>
<a href="${pageContext.request.contextPath}/">Back to Home</a>

</body>
</html>
