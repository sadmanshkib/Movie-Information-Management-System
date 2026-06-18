<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head><title>Actor List</title></head>
<body>
<jsp:include page="/header.jsp" />
<div class="container my-4">
  <div class="card">
    <div class="card-body">
      <div class="d-flex justify-content-between align-items-center mb-3">
        <h2 class="card-title">Actors</h2>
        <a class="btn btn-primary" href="addActor.jsp">Add New Actor</a>
      </div>
      <table class="table table-striped">
        <thead><tr><th>ID</th><th>Name</th><th>Actions</th></tr></thead>
        <tbody>
        <c:forEach var="a" items="${actors}">
          <tr>
            <td>${a.actorId}</td>
            <td>${a.name}</td>
            <td>
              <a class="btn btn-sm btn-outline-primary" href="ActorEditServlet?id=${a.actorId}">Edit</a>
              <a class="btn btn-sm btn-outline-danger" href="ActorDeleteServlet?id=${a.actorId}" onclick="return confirm('Delete?')">Delete</a>
            </td>
          </tr>
        </c:forEach>
        </tbody>
      </table>
      <a class="btn btn-secondary" href="../index.jsp">Back to Home</a>
    </div>
  </div>
</div>
</body>
</html>