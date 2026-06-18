<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <title>Register - MovieApp</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<jsp:include page="/header.jsp" />
  <div class="d-flex align-items-center" style="min-height:85vh;">
    <div class="container">
    <div class="row justify-content-center">
      <div class="col-md-6">
        <div class="card shadow">
          <div class="card-body">
            <h4 class="card-title mb-3">Register</h4>
            <div class="text-danger mb-2">${msg}</div>
            <form action="RegisterServlet" method="post">
              <div class="mb-3">
                <label class="form-label">Username</label>
                <input class="form-control" type="text" name="username" required>
              </div>
              <div class="mb-3">
                <label class="form-label">Password</label>
                <input class="form-control" type="password" name="userpass" required>
              </div>
              <button class="btn btn-primary" type="submit">Register</button>
              <a class="btn btn-link" href="login.jsp">Back to Login</a>
            </form>
          </div>
        </div>
      </div>
    </div>
  </div>
</div>
</body>
</html>