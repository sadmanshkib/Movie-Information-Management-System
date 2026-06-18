<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>My Movies</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.datatables.net/1.13.6/css/dataTables.bootstrap5.min.css">
    <style>
        .poster-thumb { width: 60px; height: 90px; object-fit: cover; }
        .movie-card { min-height: 260px; }
    </style>
</head>
<body>
<jsp:include page="/header.jsp" />
<div class="container my-4">
  <h2 class="mb-3">
    <c:choose>
      <c:when test="${not empty viewingUser}">
        Movies for ${viewingUser}
      </c:when>
      <c:otherwise>
        My Movie List
      </c:otherwise>
    </c:choose>
  </h2>
  <c:choose>
    <c:when test="${empty movies}">
      <div class="alert alert-info">No movies found.</div>
    </c:when>
    <c:otherwise>
      <table id="moviesTable" class="table table-striped" style="width:100%">
        <thead>
          <tr>
            <th>Poster</th>
            <th>Title</th>
            <th>Year</th>
            <th>Rating</th>
            <th>Director</th>
            <th>Genres</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          <c:forEach var="m" items="${movies}">
            <tr>
              <td>
                <img src="${m.posterUrl}" alt="poster" class="poster-thumb img-thumbnail" onerror="this.src='https://via.placeholder.com/60x90?text=No+Image'">
              </td>
              <td>${m.title}</td>
              <td>${m.releaseYear}</td>
              <td>${m.rating}</td>
              <td>${m.directorName}</td>
              <td>
                <c:forEach var="g" items="${m.genres}" varStatus="s">
                  ${g.name}${!s.last ? ', ' : ''}
                </c:forEach>
              </td>
              <td>
                <a class="btn btn-sm btn-outline-primary" href="PrepareUpdateMovie?id=${m.movieId}">Edit</a>
                <a class="btn btn-sm btn-outline-danger" href="DeleteMovieServlet?id=${m.movieId}" onclick="return confirm('Delete?')">Delete</a>
              </td>
            </tr>
          </c:forEach>
        </tbody>
      </table>
    </c:otherwise>
  </c:choose>
</div>
<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="https://cdn.datatables.net/1.13.6/js/jquery.dataTables.min.js"></script>
<script src="https://cdn.datatables.net/1.13.6/js/dataTables.bootstrap5.min.js"></script>
<script>
  $(document).ready(function() {
    $('#moviesTable').DataTable({
      pageLength: 10,
      responsive: true
    });
  });
</script>
</body>
</html>