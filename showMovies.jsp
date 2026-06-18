<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head><title>My Movies</title></head>
<body>
<h2>My Movie List</h2>
<c:choose>
  <c:when test="${empty movies}">
    <p>No movies found.</p>
  </c:when>
  <c:otherwise>
    <table border="1">
      <tr>
        <th>Title</th><th>Year</th><th>Rating</th>
        <th>Director</th><th>Actors</th><th>Genres</th>
        <th>Actions</th>
      </tr>
      <c:forEach var="m" items="${movies}">
        <tr>
          <td>${m.title}</td>
          <td>${m.releaseYear}</td>
          <td>${m.rating}</td>
          <td>${m.directorName}</td>
          <td>
            <c:forEach var="a" items="${m.actors}" varStatus="s">
              ${a.name}${!s.last ? ', ' : ''}
            </c:forEach>
          </td>
          <td>
            <c:forEach var="g" items="${m.genres}" varStatus="s">
              ${g.name}${!s.last ? ', ' : ''}
            </c:forEach>
          </td>
          <td>
            <a href="PrepareUpdateMovie?id=${m.movieId}">Edit</a> |
            <a href="DeleteMovieServlet?id=${m.movieId}" onclick="return confirm('Delete?')">Delete</a>
          </td>
        </tr>
      </c:forEach>
    </table>
  </c:otherwise>
</c:choose>
<a href="index.jsp">Back to Home</a>
</body>
</html>