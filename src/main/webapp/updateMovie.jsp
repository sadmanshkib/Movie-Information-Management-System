<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
  <title>Update Movie</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<jsp:include page="/header.jsp" />
<div class="container my-4">
  <div class="card">
    <div class="card-body">
      <h4 class="card-title">Update Movie</h4>
      <form action="UpdateMovieServlet" method="post">
        <input type="hidden" name="movieId" value="${movie.movieId}">
        <input type="hidden" name="returnUrl" value="${returnUrl}">
        <div class="mb-3">
          <label class="form-label">Title</label>
          <input class="form-control" type="text" name="title" value="${movie.title}">
        </div>
        <div class="row">
          <div class="col-md-4 mb-3">
            <label class="form-label">Year</label>
            <input class="form-control" type="number" name="releaseYear" value="${movie.releaseYear}">
          </div>
          <div class="col-md-4 mb-3">
            <label class="form-label">Rating</label>
            <input class="form-control" step="0.1" type="number" name="rating" value="${movie.rating}">
          </div>
          <div class="col-md-4 mb-3">
            <label class="form-label">Poster URL</label>
            <input class="form-control" type="text" name="posterUrl" value="${movie.posterUrl}">
          </div>
        </div>
        <div class="mb-3">
          <label class="form-label">Description</label>
          <textarea class="form-control" name="description" rows="3">${movie.description}</textarea>
        </div>
        <div class="row">
          <div class="col-md-4 mb-3">
            <label class="form-label">Director</label>
            <select class="form-select" name="directorId">
              <c:forEach var="d" items="${directors}">
                <option value="${d.directorId}" ${d.directorId == movie.directorId ? 'selected' : ''}>${d.name}</option>
              </c:forEach>
            </select>
          </div>
          <div class="col-md-4 mb-3">
            <label class="form-label">Actors (Ctrl to multi-select)</label>
            <select class="form-select" name="actorIds" multiple>
              <c:forEach var="a" items="${actors}">
                <option value="${a.actorId}" ${movie.hasActor(a.actorId) ? 'selected' : ''}>${a.name}</option>
              </c:forEach>
            </select>
          </div>
          <div class="col-md-4 mb-3">
            <label class="form-label">Genres (Ctrl to multi-select)</label>
            <select class="form-select" name="genreIds" multiple>
              <c:forEach var="g" items="${genres}">
                <option value="${g.genreId}" ${movie.hasGenre(g.genreId) ? 'selected' : ''}>${g.name}</option>
              </c:forEach>
            </select>
          </div>
        </div>
        <button class="btn btn-primary" type="submit">Update Movie</button>
        <a class="btn btn-secondary" href="index.jsp">Cancel</a>
      </form>
    </div>
  </div>
</div>
</body>
</html>