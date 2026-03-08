<%@ page import="java.util.List" %>
<%@ page import="com.student.model.Student" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Management</title>
</head>
<body>

<h2>Student Management System</h2>

<a href="StudentServlet?action=new">Add Student</a>

<br><br>

<table border="1" cellpadding="10">
<tr>
    <th>First Name</th>
    <th>Last Name</th>
    <th>Email</th>
    <th>Actions</th>
</tr>

<%
List<Student> list = (List<Student>) request.getAttribute("studentList");
if (list != null) {
    for (Student s : list) {
%>

<tr>
    <td><%= s.getFirstName() %></td>
    <td><%= s.getLastName() %></td>
    <td><%= s.getEmail() %></td>
    <td>
        <a href="StudentServlet?action=edit&id=<%= s.getId() %>">Edit</a>
        |
        <a href="StudentServlet?action=delete&id=<%= s.getId() %>"
   onclick="return confirm('Are you sure you want to delete this student?');">
   Delete
</a>
    </td>
</tr>

<%
    }
}
%>

</table>

</body>
</html>