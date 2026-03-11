<%@page import="model.st_info"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.lang.reflect.Array"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">

</head>
<body>
<div class="container">
			<div class="row">
				<div class="col-8 mx-auto mt-3 p-5 card">
<h2>Registration Details</h2>
<hr>
<table class="table">
<tr>
<th>ID</th>
<th>Name</th>
<th>Email</th>
<th>Contact</th>
<th>Age</th>
<th>Location</th>
<th colspan="2">Action</th>
</tr>



<%
ArrayList<st_info>  al = (ArrayList)request.getAttribute("data");
for(st_info st : al)
{ %> 
<tr>
<td><%= st.getId() %></td>
<td><%= st.getName() %></td>
<td><%= st.getEmail() %></td>
<td><%= st.getContact() %></td>
<td><%= st.getAge() %></td>
<td><%= st.getLoaction() %></td>
<td><a href="delete?sid=<%=st.getId()%> " class="btn btn-danger">Delete</a></td>
<td><a href="edit?eid=<%= st.getId() %>" class="btn btn-primary">Update</a></td>	
	</tr>
<%}
%>

</table>
<a href="index.jsp"  class="btn btn-success">Back to Registration form</a>
</div>
</div>
</div>

</body>
</html>