<%@page import="java.util.List"%>
<%@page import="springmvcprojects.Dto.Students"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert</title>
</head>
<body>
<%
List<Students> list =(List<Students>) request.getAttribute("Data");
if(list==null){%>
	<h2>Data Base is Empty</h2>
<%}else{ %>
${Data}
<%} %>


</body>
</html>