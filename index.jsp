<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Home</title></head>
<body>
<h1>Welcome ${username}</h1>
<hr>
<a href="PrepareAddMovie">Add New Movie</a> |
<a href="SearchMovieServlet?action=all">View My Movies</a>
<br><br>
<form action="SearchMovieServlet" method="get">
    <input type="text" name="keyword" placeholder="Search by title">
    <input type="submit" value="Search">
</form>
<br>
<a href="LogoutServlet">Logout</a>

</body>
</html>