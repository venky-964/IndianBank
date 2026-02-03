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
String data = (String)request.getAttribute("msg");
out.println(data);
out.println("<br><br>");
%>
Return to&nbsp<a href = "index.html">Login page</a>
</center>
</body>
</html>