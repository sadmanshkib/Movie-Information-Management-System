<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Add Actor</title></head>
<body>
<jsp:include page="/header.jsp" />
<div class="container my-4">
  <div class="card">
    <div class="card-body">
      <h2 class="card-title">Add Actor</h2>
      <form action="${pageContext.request.contextPath}/admin/ActorAddServlet" method="post">
        <input type="hidden" name="returnUrl" value="<%= request.getContextPath() %>/admin/ActorListServlet" />
        <div class="mb-3">
          <label class="form-label">Name</label>
          <input class="form-control" type="text" name="name">
        </div>
        <button class="btn btn-primary" type="submit">Add</button>
        <a class="btn btn-secondary" href="${pageContext.request.contextPath}/admin/ActorListServlet">Cancel</a>
      </form>
    </div>
  </div>
</div>
</body>
</html>