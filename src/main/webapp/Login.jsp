<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
 <h2>Student Login</h2>
    
    <% String msg = (String) request.getAttribute("msg"); %>
<% if(msg != null){ %>
    <p style="color:red;"><%= msg %></p>
<% } %>
    
    <form action="Login" method="post">
        Email: <input type="email" name="email" required><br><br>
        Password: <input type="password" name="password" required><br><br>
        <input type="submit" value="Login">
    </form>
</body>
</html>