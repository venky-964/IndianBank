<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
     <%@ page import = "com.pack1.LoginBean"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Indian Bank</title>
<link rel = "stylesheet" href= "new1.css">
</head>
<body class = "main">
<div class = "main1">
<div>
<center>
<%LoginBean lbean = (LoginBean)session.getAttribute("lbean");%>
<%--
out.println(lbean.getFname()+"<br><br>");
out.println(lbean.getLname()+"<br><br>");
out.println(lbean.getAccnumber()+"<br><br>");
out.println(lbean.getBranch()+"<br><br>");
out.println(lbean.getIfsccode()+"<br><br>");
out.println(lbean.getAcctype()+"<br><br>");
out.println(lbean.getPannumber()+"<br><br>");
out.println(lbean.getAtmnumber()+"<br><br>");
out.println(lbean.getMobile()+"<br><br>");
out.println(lbean.getAddress()+"<br><br>");
out.println(lbean.getBalance()+"<br><br>");
--%>
<table>
<tr>
<td>
<% out.println("FirstName:");%>
</td>
<td>
<% out.println(lbean.getFname());%>
</td>
</tr>
<tr>
<td>
<% out.println("LastName:");%>
</td>
<td>
<% out.println(lbean.getLname());%>
</td>
</tr>
<tr>
<td>
<% out.println("AccountNumber:");%>
</td>
<td>
<% out.println(lbean.getAccnumber());%>
</td>
</tr>
<tr>
<td>
<% out.println("Account Branch:");%>
</td>
<td>
<% out.println(lbean.getBranch());%>
</td>
</tr>
<tr>
<td>
<% out.println("IFSC Code:");%>
</td>
<td>
<% out.println(lbean.getIfsccode());%>
</td>
</tr>
<tr>
<td>
<% out.println("AccountType:");%>
</td>
<td>
<% out.println(lbean.getAcctype());%>
</td>
</tr>
<tr>
<td>
<% out.println("Pan card Number:");%>
</td>
<td>
<% out.println(lbean.getPannumber());%>
</td>
</tr>
<tr>
<td>
<% out.println("ATM card number:");%>
</td>
<td>
<% out.println(lbean.getAtmnumber());%>
</td>
</tr>
<tr>
<td>
<% out.println("MobileNumber:");%>
</td>
<td>
<% out.println(lbean.getMobile());%>
</td>
</tr>
<tr>
<td>
<% out.println("Address:");%>
</td>
<td>
<% out.println(lbean.getAddress());%>
</td>
</tr>
<tr>
<td>
<% out.println("Balance:");%>
</td>
<td>
<% out.println(lbean.getBalance());%>
</td>
</tr>
</table>
</center>
</div><br>
<a href = "index.html" class="one">logout</a>
</div>
</body>
</html>