<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Patient Registration</title>
<style>
body{font-family:Arial;background:#f4f6f7;}
form{width:400px;margin:auto;background:#fff;padding:20px;border-radius:8px;}
input,textarea,select{width:100%;padding:8px;margin:6px 0;}
button{background:#28a745;color:white;padding:10px;border:none;width:100%;}
</style>
</head>
<body>

<h2 align="center">Hospital Patient Registration</h2>

<form action="RegisterServlet" method="post">
    <input type="text" name="fullname" placeholder="Full Name" required>
    <input type="email" name="email" placeholder="Email" required>
    <input type="password" name="password" placeholder="Password" required>

    <select name="gender">
        <option value="Male">Male</option>
        <option value="Female">Female</option>
    </select>

    <input type="number" name="age" placeholder="Age">
    <input type="text" name="phone" placeholder="Phone Number">
    <textarea name="address" placeholder="Address"></textarea>

    <button type="submit">Register</button>
</form>

</body>
</html>