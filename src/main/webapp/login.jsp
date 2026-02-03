<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
     <%@ page import = "com.pack1.LoginBean"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Indian Bank</title>
<link rel = "stylesheet" href= "new2.css">
</head>
<body>
<center>
<%
LoginBean lbean = (LoginBean)session.getAttribute("lbean");
out.println("welcome Mr."+ lbean.getFname()+" "+lbean.getLname()+"<br><br>");
%>
<a href = "view">view Details</a>
</center>
</body>
</html>