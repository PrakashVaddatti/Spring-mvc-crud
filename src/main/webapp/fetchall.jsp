<%@page import="springmvcprojects.Dto.Students"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>



<table border="">
<tr>
<th>Id</th>
<th>Name</th>
<th>Email</th>
<th>Password</th>
<th>Delete</th>
<th>Edit</th>
</tr>

<% List<Students> list=(List<Students>) request.getAttribute("Data");
if(list==null || list.isEmpty()){
%>
<h2>Data Base is Empty</h2>
<%}else{ %>
<% for(Students s:list){ %>
<tr>
<td><%=s.getId() %></td>
<td><%=s.getName() %></td>
<td><%=s.getEmail() %></td>
<td><%=s.getPassword()%></td>
<td><a href="did?id=<%= s.getId()%>">Delete</a></td>
<td><a href="update.jsp?id=<%=s.getId() %>&&name=<%=s.getName()%>&&email=<%=s.getEmail()%>&&password=<%=s.getPassword()%>">Edit</a></td>
</tr>
<%} %>
<%} %>
</table>
</body>
</html>