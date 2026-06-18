<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <title>Admin Login - MovieApp</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<jsp:include page="/header.jsp" />
  <div class="container d-flex align-items-center" style="min-height: calc(100vh - 80px);">
    <div class="row justify-content-center w-100">
      <div class="col-md-5">
        <div class="card shadow">
          <div class="card-body">
            <h4 class="card-title mb-3">Admin Login</h4>
            <div class="text-danger mb-2">${msg}</div>
            <form action="AdminLoginServlet" method="post">
              <div class="mb-3">
                <label class="form-label">Username</label>
                <input class="form-control" type="text" name="username" required>
              </div>
              <div class="mb-3">
                <label class="form-label">Password</label>
                <input class="form-control" type="password" name="userpass" required>
              </div>
              <button class="btn btn-primary" type="submit">Login as Admin</button>
              <a class="btn btn-link" href="login.jsp">User Login</a>
            </form>
          </div>
        </div>
      </div>
    </div>
  </div>
</body>
</html>