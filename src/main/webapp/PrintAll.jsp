<%@page import="com.dto.Student"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Print All</title>
</head>
<body>

	<% List<Student> list = (List<Student>) request.getAttribute("list");%>
	
	<table border="2">
		<tr>
			<th>ID</th>
			<th>NAME</th>
			<th>EMAIL</th>
			<th>PHONE</th>
			<th>ADDRESS</th>
			<th colspan="2">ACTION</th>
		</tr>
		<% for(Student s : list){ %>
			
			<tr>
				<td><%= s.getId() %></td>
				<td><%= s.getName() %></td>
				<td><%= s.getEmail() %></td>
				<td><%= s.getPhone() %></td>
				<td><%= s.getAddress() %></td>
				<td><a href="update?id=<%= s.getId()%>"><button>UPDATE</button></a></td>
				<td><a href="delete?id=<%= s.getId()%>"><button>DELETE</button></a></td>
			</tr>
	
		<%} %>
		
	</table>
	
</body>
</html>








