<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Register</title></head>
<body>
<h3>${msg}</h3>
<form action="RegisterServlet" method="post">
  Username: <input type="text" name="username"><br>
  Password: <input type="password" name="userpass"><br>
  <input type="submit" value="Register">
</form>
<a href="login.jsp">Back to Login</a>
</body>
</html>