<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<html>
<head>
<title>Hospital Login</title>
</head>
<body>
<h2>Hospital Management System - Login</h2>
<form action="LoginServlet" method="post">
FullName:<input type="text" name="fullname"><br><br>
Email:<input type="email" name="email" required><br><br>
Password:<input type="password" name="password" required><br><br>
<input type="submit" value="Login">
</form>
</body>
</html>