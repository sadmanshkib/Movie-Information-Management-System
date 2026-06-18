<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
  <title>Add Movie</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<jsp:include page="/header.jsp" />
<div class="container my-4">
  <div class="card">
    <div class="card-body">
      <h4 class="card-title">Add New Movie</h4>
      <form action="AddMovieServlet" method="post">
        <input type="hidden" name="returnUrl" value="${returnUrl}">
        <div class="mb-3">
          <label class="form-label">Title</label>
          <input class="form-control" type="text" name="title" required>
        </div>
        <!-- Duplicate modal trigger -->
        <c:if test="${duplicate}">
          <div class="alert alert-warning" role="alert">${dupMsg}</div>
          <script>
            // show browser alert as popup fallback
            alert('${dupMsg}');
          </script>
        </c:if>
        <div class="row">
          <div class="col-md-4 mb-3">
            <label class="form-label">Year</label>
            <input class="form-control" type="number" name="releaseYear">
          </div>
          <div class="col-md-4 mb-3">
            <label class="form-label">Rating</label>
            <input class="form-control" step="0.1" type="number" name="rating">
          </div>
          <div class="col-md-4 mb-3">
            <label class="form-label">Poster URL</label>
            <input class="form-control" type="text" name="posterUrl">
          </div>
        </div>
        <div class="mb-3">
          <label class="form-label">Description</label>
          <textarea class="form-control" name="description" rows="3"></textarea>
        </div>
        <div class="row">
          <div class="col-md-4 mb-3">
            <label class="form-label">Director</label>
            <select class="form-select" name="directorId">
              <c:forEach var="d" items="${directors}">
                <option value="${d.directorId}">${d.name}</option>
              </c:forEach>
            </select>
          </div>
          <div class="col-md-4 mb-3">
            <label class="form-label">Actors (Ctrl to multi-select)</label>
            <select class="form-select" name="actorIds" multiple>
              <c:forEach var="a" items="${actors}">
                <option value="${a.actorId}">${a.name}</option>
              </c:forEach>
            </select>
          </div>
          <div class="col-md-4 mb-3">
            <label class="form-label">Genres (Ctrl to multi-select)</label>
            <select class="form-select" name="genreIds" multiple>
              <c:forEach var="g" items="${genres}">
                <option value="${g.genreId}">${g.name}</option>
              </c:forEach>
            </select>
          </div>
        </div>
        <button class="btn btn-primary" type="submit">Add Movie</button>
        <a class="btn btn-secondary" href="index.jsp">Cancel</a>
      </form>
    </div>
  </div>
</div>
</body>
</html>