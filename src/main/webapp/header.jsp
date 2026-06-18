<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!-- Bootstrap CSS to ensure consistent admin UI -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
<nav class="navbar navbar-expand-lg navbar-light bg-light">
  <div class="container-fluid">
    <div class="d-flex align-items-center">
      <a class="navbar-brand mb-0" href="${pageContext.request.contextPath}/index.jsp">MovieApp</a>
      <span class="navbar-text ms-2">Welcome, ${sessionScope.username != null ? sessionScope.username : 'Guest'}</span>
    </div>
    <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#mainNav" aria-controls="mainNav" aria-expanded="false" aria-label="Toggle navigation">
      <span class="navbar-toggler-icon"></span>
    </button>
    <div class="collapse navbar-collapse justify-content-end" id="mainNav">
      <ul class="navbar-nav">
        <c:if test="${sessionScope.role != null and fn:toLowerCase(sessionScope.role) == 'admin'}">
            <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/AdminDashboard">Admin Dashboard</a></li>
        </c:if>
        <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/index.jsp">Home</a></li>
        <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/AdvancedSearchServlet">Search</a></li>
        <c:if test="${sessionScope.role != null and fn:toLowerCase(sessionScope.role) == 'admin'}">
            <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/admin/DirectorListServlet">Directors</a></li>
            <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/admin/ActorListServlet">Actors</a></li>
            <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/admin/GenreListServlet">Genres</a></li>
        </c:if>
        <c:choose>
          <c:when test="${sessionScope.username != null}">
            <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/LogoutServlet">Logout</a></li>
          </c:when>
          <c:otherwise>
            <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/login.jsp">Login</a></li>
          </c:otherwise>
        </c:choose>
      </ul>
    </div>
  </div>
</nav>
<!-- Bootstrap JS for navbar toggling -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>