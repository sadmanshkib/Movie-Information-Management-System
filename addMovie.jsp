<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head><title>Add Movie</title></head>
<body>
<h2>Add New Movie</h2>
<form action="AddMovieServlet" method="post">
    Title: <input type="text" name="title"><br>
    Year: <input type="number" name="releaseYear"><br>
    Rating: <input type="number" step="0.1" name="rating"><br>
    Poster URL: <input type="text" name="posterUrl"><br>
    Description: <textarea name="description"></textarea><br>
    Director:
    <select name="directorId">
        <c:forEach var="d" items="${directors}">
            <option value="${d.directorId}">${d.name}</option>
        </c:forEach>
    </select><br>
    Actors (hold Ctrl for multiple):
    <select name="actorIds" multiple>
        <c:forEach var="a" items="${actors}">
            <option value="${a.actorId}">${a.name}</option>
        </c:forEach>
    </select><br>
    Genres (hold Ctrl for multiple):
    <select name="genreIds" multiple>
        <c:forEach var="g" items="${genres}">
            <option value="${g.genreId}">${g.name}</option>
        </c:forEach>
    </select><br>
    <input type="submit" value="Add Movie">
</form>
<a href="index.jsp">Cancel</a>
</body>
</html>