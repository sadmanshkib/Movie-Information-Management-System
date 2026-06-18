<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
  <title>Done</title>
  <c:choose>
    <c:when test="${not empty returnUrl}">
      <meta http-equiv="refresh" content="2;url=${returnUrl}">
    </c:when>
    <c:otherwise>
      <meta http-equiv="refresh" content="3;url=index.jsp">
    </c:otherwise>
  </c:choose>
</head>
<body>
<jsp:include page="/header.jsp" />
<h1>${msg}</h1>
<c:choose>
  <c:when test="${not empty returnUrl}">
    <p>You will be redirected back in 2 seconds. <a href="${returnUrl}">Click here</a> if not.</p>
  </c:when>
  <c:otherwise>
    <p>You will be redirected to home in 3 seconds. <a href="index.jsp">Click here</a> if not.</p>
  </c:otherwise>
</c:choose>
</body>
</html>