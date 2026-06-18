<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Add Director</title></head>
<body>
<jsp:include page="/header.jsp" />
<div class="container my-4">
  <div class="card">
    <div class="card-body">
      <h2 class="card-title">Add Director</h2>
      <form action="DirectorAddServlet" method="post">
        <input type="hidden" name="returnUrl" value="<%= request.getContextPath() %>/admin/DirectorListServlet" />
        <div class="mb-3">
          <label class="form-label">Name</label>
          <input class="form-control" type="text" name="name">
        </div>
        <button class="btn btn-primary" type="submit">Add</button>
        <a class="btn btn-secondary" href="DirectorListServlet">Cancel</a>
      </form>
    </div>
  </div>
</div>
</body>
</html>