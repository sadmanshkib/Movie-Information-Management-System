<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>MovieApp - Home</title>
    <!-- Bootstrap 5 -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- DataTables CSS -->
    <link rel="stylesheet" href="https://cdn.datatables.net/1.13.6/css/dataTables.bootstrap5.min.css">
    <style>
        /* Reduced darkness by ~50% for better contrast */
        body.dark-mode { background-color: #2f2f2f; color: #eaeaea; }
        .card.dark-mode { background-color: #3b3b3b; color: #eaeaea; }
        .poster-thumb { width: 60px; height: 90px; object-fit: cover; }
    </style>
</head>
<body>
<jsp:include page="/header.jsp" />
<div class="container my-4">
  <div class="d-flex justify-content-between align-items-center mb-3">
    <h1 class="h3">Welcome, ${username}</h1>
    <form class="d-flex" action="SearchMovieServlet" method="get">
      <input class="form-control me-2" type="search" placeholder="Search movies..." aria-label="Search" name="keyword">
      <button class="btn btn-outline-primary" type="submit">Search</button>
    </form>
  </div>
  <p class="text-muted">Top rated movies</p>

  <jsp:useBean id="ms" class="com.movieapp.service.MovieService" scope="page" />
  <%
    String user = (String) session.getAttribute("username");
    java.util.List<com.movieapp.vo.Movie> top = new java.util.ArrayList<>();
    if (user != null) {
        top = new com.movieapp.service.MovieService().getTopMovies(user, 5);
    }
  %>

  <div class="row">
    <c:forEach var="m" items="${pageScope.top}" varStatus="s">
      <!-- placeholder: will be replaced by scriptlet rendering below -->
    </c:forEach>
    <div class="col-12">
      <div class="row row-cols-1 row-cols-md-5 g-3">
        <% for (com.movieapp.vo.Movie m : top) { %>
          <div class="col">
            <div class="card h-100">
              <img src="<%= m.getPosterUrl() == null || m.getPosterUrl().isBlank() ? "https://via.placeholder.com/120x180?text=No+Image" : m.getPosterUrl() %>" class="card-img-top" alt="poster" style="height:180px; object-fit:cover;">
              <div class="card-body">
                <h6 class="card-title"><%= m.getTitle() %></h6>
                <p class="mb-1">Year: <%= m.getReleaseYear() %></p>
                <p class="mb-0">Rating: <%= m.getRating() == null ? "N/A" : m.getRating() %></p>
              </div>
            </div>
          </div>
        <% } %>
      </div>

      <div class="d-flex justify-content-center gap-3 pt-4">
        <a class="btn btn-primary px-4" href="PrepareAddMovie">Add New Movie</a>
        <a class="btn btn-secondary px-4" href="SearchMovieServlet?action=all">View My Movies</a>
        <a class="btn btn-outline-primary px-4" href="AllMovies">View All Movies</a>
      </div>
    </div>
  </div>
</div>

<!-- Scripts -->
<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
<script>
  const darkToggleEl = document.getElementById('darkToggle');
  if (darkToggleEl) {
    darkToggleEl.addEventListener('click', function(){
      document.body.classList.toggle('dark-mode');
      document.querySelectorAll('.card').forEach(c => c.classList.toggle('dark-mode'));
    });
  }
</script>
</body>
</html>