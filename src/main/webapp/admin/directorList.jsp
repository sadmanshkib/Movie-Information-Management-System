<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head><title>Director List</title></head>
<body>
<jsp:include page="/header.jsp" />
<div class="container my-4">
  <div class="card">
    <div class="card-body">
      <div class="d-flex justify-content-between align-items-center mb-3">
        <h2 class="card-title">Directors</h2>
        <a class="btn btn-primary" href="addDirector.jsp">Add New Director</a>
      </div>
      <table class="table table-striped">
        <thead><tr><th>ID</th><th>Name</th><th>Actions</th></tr></thead>
        <tbody>
        <c:forEach var="d" items="${directors}">
          <tr>
            <td>${d.directorId}</td>
            <td>${d.name}</td>
            <td>
              <a class="btn btn-sm btn-outline-primary" href="DirectorEditServlet?id=${d.directorId}">Edit</a>
              <a class="btn btn-sm btn-outline-danger" href="DirectorDeleteServlet?id=${d.directorId}" onclick="return confirm('Delete?')">Delete</a>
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