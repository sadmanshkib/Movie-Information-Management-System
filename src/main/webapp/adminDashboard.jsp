<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
  <title>Admin Dashboard - MovieApp</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
  <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
</head>
<body>
<jsp:include page="/header.jsp" />
<div class="container my-4">
  <h2>Admin Dashboard</h2>

  <div class="row g-3 mb-4">
    <div class="col-md-3">
      <div class="card text-white bg-primary">
        <div class="card-body">
          <h5 class="card-title">Total Movies</h5>
          <p class="card-text fs-3"><strong>${totalMovies}</strong></p>
        </div>
      </div>
    </div>
    <div class="col-md-3">
      <div class="card text-white bg-success">
        <div class="card-body">
          <h5 class="card-title">Total Users</h5>
          <p class="card-text fs-3"><strong>${totalUsers}</strong></p>
        </div>
      </div>
    </div>
    <div class="col-md-3">
      <div class="card text-white bg-info">
        <div class="card-body">
          <h5 class="card-title">Directors</h5>
          <p class="card-text fs-3"><strong>${totalDirectors}</strong></p>
        </div>
      </div>
    </div>
    <div class="col-md-3">
      <div class="card bg-light">
        <div class="card-body">
          <h5 class="card-title">Top Movie</h5>
          <c:choose>
            <c:when test="${not empty topMovies}">
              <p class="mb-0"><strong>${topMovies[0].title}</strong></p>
              <p class="text-muted small">Rating: ${topMovies[0].rating}</p>
            </c:when>
            <c:otherwise>
              <p class="mb-0 text-muted">No rated movies yet</p>
            </c:otherwise>
          </c:choose>
        </div>
      </div>
    </div>
  </div>

  <div class="row">
    <div class="col-md-6">
      <div class="card mb-3">
        <div class="card-body">
          <h5 class="card-title">Genre Distribution</h5>
          <canvas id="genrePie" width="400" height="300"></canvas>
          <div id="genreLegend" class="mt-3 d-flex flex-wrap gap-2"></div>
        </div>
      </div>
    </div>

    <div class="col-md-6">
      <div class="row">
        <div class="col-md-6">
          <div class="card mb-3 h-100">
            <div class="card-body">
              <h5 class="card-title">Top 5 Movies</h5>
              <ol class="list-group list-group-numbered">
                <c:forEach var="m" items="${topMovies}">
                  <li class="list-group-item d-flex justify-content-between align-items-start">
                    <div class="ms-2 me-auto">
                      <div class="fw-bold">${m.title}</div>
                    </div>
                    <span class="badge bg-primary rounded-pill">${m.rating}</span>
                  </li>
                </c:forEach>
                <c:if test="${empty topMovies}">
                  <li class="list-group-item">No movies available</li>
                </c:if>
              </ol>
            </div>
          </div>
        </div>
        <div class="col-md-6">
          <div class="card mb-3 h-100">
            <div class="card-body">
              <h5 class="card-title">Users</h5>
              <table class="table">
                <thead><tr><th>Username</th><th>Role</th><th>Actions</th></tr></thead>
                <tbody>
                  <c:forEach var="u" items="${users}">
                    <tr>
                      <td>${u.username}</td>
                      <td>${u.role}</td>
                      <td>
                        <a class="btn btn-sm btn-outline-primary me-2" href="${pageContext.request.contextPath}/admin/UserMovies?username=${u.username}">View Movies</a>
                        <a class="btn btn-sm btn-outline-danger" href="${pageContext.request.contextPath}/admin/DeleteUser?username=${u.username}" onclick="return confirm('Delete user ${u.username}? This will remove their movies too.')">Delete</a>
                      </td>
                    </tr>
                  </c:forEach>
                </tbody>
              </table>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>

  <c:if test="${param.msg == 'user_deleted'}">
    <div class="alert alert-success">User deleted successfully.</div>
  </c:if>
  <c:if test="${not empty error}">
    <div class="alert alert-danger">${error}</div>
  </c:if>
</div>
<script>
  // prepare genre data
  const labels = [
    <c:forEach var="entry" items="${genreCounts.entrySet()}" varStatus="s">
      "${entry.key}"<c:if test="${!s.last}">,</c:if>
    </c:forEach>
  ];
  const dataVals = [
    <c:forEach var="entry" items="${genreCounts.entrySet()}" varStatus="s">
      ${entry.value}<c:if test="${!s.last}">,</c:if>
    </c:forEach>
  ];

  // generate a color palette
  function genColors(n) {
    const palette = [];
    for (let i=0;i<n;i++) {
      const hue = Math.floor((i * 360 / n));
      palette.push(`hsl(${hue} 70% 50%)`);
    }
    return palette;
  }

  const colors = genColors(dataVals.length);
  const ctx = document.getElementById('genrePie').getContext('2d');
  new Chart(ctx, {
    type: 'pie',
    data: {
      labels: labels,
      datasets: [{ data: dataVals, backgroundColor: colors }]
    },
    options: {
      responsive: true,
      plugins: { legend: { display: false } }
    }
  });

  // build persistent legend with percentages
  (function buildLegend() {
    const legendEl = document.getElementById('genreLegend');
    if (!legendEl) return;
    legendEl.innerHTML = '';
  })();
</script>
</body>
</html>