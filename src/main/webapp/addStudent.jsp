<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Student</title>
</head>
<body>

<h2>Add Student</h2>

<form action="<%= request.getContextPath() %>/StudentServlet" method="post">

    <input type="hidden" name="action" value="insert">

    First Name:
    <input type="text" name="firstName" required><br><br>

    Last Name:
    <input type="text" name="lastName" required><br><br>

    Email:
    <input type="email" name="email" required><br><br>

    <input type="submit" value="Save">
</form>

<br>
<a href="StudentServlet">Back to List</a>

</body>
</html>