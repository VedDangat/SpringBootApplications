
<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Update Student</title>
</head>
<body>

<h2 style="color:blue">Update Student Details</h2>

<form action="${pageContext.request.contextPath}/admin/update"
      method="post">

    <label>Roll Number</label>
    <input type="number"
           name="rollno"
           value="${student.rollno}"
           readonly>
    <br><br>

    <label>Name</label>
    <input type="text"
           name="name"
           value="${student.name}"
           required>
    <br><br>

    <label>Mobile Number</label>
    <input type="tel"
           name="mobno"
           value="${student.mobno}"
           required>
    <br><br>

    <label>Username</label>
    <input type="text"
           name="username"
           value="${student.username}"
           required>
    <br><br>

    <label>Password</label>
    <input type="password"
           name="password"
           value="${student.password}"
           required>
    <br><br>

    <input type="submit" value="Update Student">

</form>

<br>

<a href="${pageContext.request.contextPath}/admin/dashboard">
    Back to Admin Dashboard
</a>

</body>
</html>
