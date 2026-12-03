
<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>

<%@ page import="com.app.model.Student" %>
<%@ page import="java.util.Iterator" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard</title>
</head>
<body>

<h1 style="color:green">Welcome Admin!</h1>

<h2>All Registered Students</h2>

<table border="1" cellpadding="10">

    <tr>
        <th>Roll Number</th>
        <th>Name</th>
        <th>Mobile Number</th>
        <th>Username</th>
        <th>Action</th>
    </tr>

    <%
        Iterable<Student> students =
                (Iterable<Student>) request.getAttribute("students");

        Iterator<Student> itr = students.iterator();

        while (itr.hasNext()) {

            Student s = itr.next();
    %>

    <tr>

        <td><%= s.getRollno() %></td>
        <td><%= s.getName() %></td>
        <td><%= s.getMobno() %></td>
        <td><%= s.getUsername() %></td>

        <td>

            <a href="${pageContext.request.contextPath}/admin/update/<%= s.getRollno() %>">
                <button type="button">Update</button>
            </a>

            <form
                    action="${pageContext.request.contextPath}/admin/delete/<%= s.getRollno() %>"
                    method="post"
                    style="display:inline;"
                    onsubmit="return confirm('Are you sure you want to delete this student?');">

                <input type="submit" value="Delete">

            </form>

        </td>

    </tr>

    <%
        }
    %>

</table>

<br>

<a href="${pageContext.request.contextPath}/logout">Logout</a>

</body>
</html>
