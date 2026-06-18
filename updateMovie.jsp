<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head><title>Update Movie</title></head>
<body>
<h2>Update Movie</h2>
<form action="UpdateMovieServlet" method="post">
    <input type="hidden" name="movieId" value="${movie.movieId}">
    Title: <input type="text" name="title" value="${movie.title}"><br>
    Year: <input type="number" name="releaseYear" value="${movie.releaseYear}"><br>
    Rating: <input type="number" step="0.1" name="rating" value="${movie.rating}"><br>
    Poster URL: <input type="text" name="posterUrl" value="${movie.posterUrl}"><br>
    Description: <textarea name="description">${movie.description}</textarea><br>
    Director:
    <select name="directorId">
        <c:forEach var="d" items="${directors}">
            <option value="${d.directorId}" ${d.directorId == movie.directorId ? 'selected' : ''}>${d.name}</option>
        </c:forEach>
    </select><br>
    Actors:
    <select name="actorIds" multiple>
        <c:forEach var="a" items="${actors}">
            <option value="${a.actorId}" ${movie.hasActor(a.actorId) ? 'selected' : ''}>${a.name}</option>
        </c:forEach>
    </select><br>
    Genres:
    <select name="genreIds" multiple>
        <c:forEach var="g" items="${genres}">
            <option value="${g.genreId}" ${movie.hasGenre(g.genreId) ? 'selected' : ''}>${g.name}</option>
        </c:forEach>
    </select><br>
    <input type="submit" value="Update Movie">
</form>
<a href="index.jsp">Cancel</a>
</body>
</html>
