<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
  <title>Advanced Search</title>
</head>
<body>
<jsp:include page="/header.jsp" />
<div class="container my-4">
  <div class="card">
    <div class="card-body">
      <h3 class="card-title mb-3">Advanced Movie Search</h3>
      <form action="AdvancedSearchServlet" method="post">
        <div class="row g-3">
          <div class="col-md-6">
            <label class="form-label">Title</label>
            <input class="form-control" type="text" name="title" placeholder="Part of title">
          </div>
          <div class="col-md-6">
            <label class="form-label">Director</label>
            <select class="form-select" name="directorId">
              <option value="">All</option>
              <c:forEach var="d" items="${directors}">
                <option value="${d.directorId}">${d.name}</option>
              </c:forEach>
            </select>
          </div>

          <div class="col-md-6">
            <label class="form-label">Actor</label>
            <select class="form-select" name="actorId">
              <option value="">All</option>
              <c:forEach var="a" items="${actors}">
                <option value="${a.actorId}">${a.name}</option>
              </c:forEach>
            </select>
          </div>

          <div class="col-md-6">
            <label class="form-label">Genre</label>
            <select class="form-select" name="genreId">
              <option value="">All</option>
              <c:forEach var="g" items="${genres}">
                <option value="${g.genreId}">${g.name}</option>
              </c:forEach>
            </select>
          </div>

          <div class="col-md-3">
            <label class="form-label">Year From</label>
            <input class="form-control" type="number" name="yearFrom" placeholder="e.g. 1990">
          </div>
          <div class="col-md-3">
            <label class="form-label">Year To</label>
            <input class="form-control" type="number" name="yearTo" placeholder="e.g. 2020">
          </div>
          <div class="col-md-3">
            <label class="form-label">Rating From</label>
            <input class="form-control" step="0.1" type="number" name="ratingFrom" placeholder="0.0">
          </div>
          <div class="col-md-3">
            <label class="form-label">Rating To</label>
            <input class="form-control" step="0.1" type="number" name="ratingTo" placeholder="10.0">
          </div>

          <div class="col-12 d-flex justify-content-end">
            <a class="btn btn-secondary me-2" href="index.jsp">Cancel</a>
            <button class="btn btn-primary" type="submit">Search</button>
          </div>
        </div>
      </form>
    </div>
  </div>
</div>
</body>
</html>