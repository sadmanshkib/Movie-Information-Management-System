<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Login</title></head>
<body>
<h3>${msg}</h3>
<form action="LoginServlet" method="post">
  Username: <input type="text" name="username"><br>
  Password: <input type="password" name="userpass"><br>
  <input type="submit" value="Login">
</form>
<a href="register.jsp">New user? Register</a>
</body>
</html>