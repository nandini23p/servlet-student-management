<%@page import="com.dto.Student"%>
<%
Student s = (Student) request.getAttribute("student");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Student</title>
</head>
<body>

<h2>Update Student</h2>

<form action="update" method="post">

<input type="hidden" name="id" value="<%= s.getId() %>">

Name: <input type="text" name="name" value="<%= s.getName() %>"><br><br>
Email: <input type="email" name="email" value="<%= s.getEmail() %>"><br><br>
Phone: <input type="tel" name="phone" value="<%= s.getPhone() %>"><br><br>
Address: <input type="text" name="address" value="<%= s.getAddress() %>"><br><br>
Password: <input type="password" name="password" value="<%= s.getPassword() %>"><br><br>

<button>Update</button>

</form>

</body>
</html>