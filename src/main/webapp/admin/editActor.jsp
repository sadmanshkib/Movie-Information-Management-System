<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Edit Actor</title></head>
<body>
<jsp:include page="/header.jsp" />
<div class="container my-4">
  <div class="card">
    <div class="card-body">
      <h2 class="card-title">Edit Actor</h2>
      <form action="ActorUpdateServlet" method="post">
        <input type="hidden" name="id" value="${actor.actorId}">
        <div class="mb-3">
          <label class="form-label">Name</label>
          <input class="form-control" type="text" name="name" value="${actor.name}">
        </div>
        <button class="btn btn-primary" type="submit">Update</button>
        <a class="btn btn-secondary" href="ActorListServlet">Cancel</a>
      </form>
    </div>
  </div>
</div>
</body>
</html>