<%@ page import="com.student.model.Student" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Student</title>
</head>
<body>

<%
    Student student = (Student) request.getAttribute("student");
%>

<h2>Update Student</h2>

<form action="<%= request.getContextPath() %>/StudentServlet" method="post">

    <input type="hidden" name="action" value="update">
    <input type="hidden" name="id" value="<%= student.getId() %>">

    First Name:
    <input type="text" name="firstName" value="<%= student.getFirstName() %>" required><br><br>

    Last Name:
    <input type="text" name="lastName" value="<%= student.getLastName() %>" required><br><br>

    Email:
    <input type="email" name="email" value="<%= student.getEmail() %>" required><br><br>

    <input type="submit" value="Update Student">
</form>

<br>
<a href="StudentServlet">Back</a>

</body>
</html>