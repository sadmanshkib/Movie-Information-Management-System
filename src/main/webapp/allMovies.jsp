<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<html>
<head>
    <title>All Movies</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<jsp:include page="/header.jsp" />
<div class="container my-4">
    <h2>All Movies</h2>
    <% String currentUrl = request.getRequestURI() + (request.getQueryString() != null ? "?" + request.getQueryString() : ""); %>
    <c:if test="${param.msg == 'added'}">
        <div class="alert alert-success">Movie added to your list.</div>
    </c:if>
    <c:if test="${param.msg == 'duplicate'}">
        <div class="alert alert-warning">You already have this movie in your list.</div>
    </c:if>
    <c:if test="${empty movies}">
        <div class="alert alert-info">No movies found.</div>
    </c:if>
    <c:if test="${not empty movies}">
        <table class="table table-striped">
            <thead>
            <tr><th>Poster</th><th>Title</th><th>Year</th><th>Rating</th><th>Owner</th><th>Actions</th></tr>
            </thead>
            <tbody>
            <c:forEach var="m" items="${movies}">
                <tr>
                    <td><img src="${m.posterUrl}" alt="poster" style="width:60px;height:90px;object-fit:cover;" onerror="this.src='https://via.placeholder.com/60x90?text=No+Image'"></td>
                    <td>${m.title}</td>
                    <td>${m.releaseYear}</td>
                    <td>${m.rating}</td>
                    <td>${m.username}</td>
                    <td>
                        <c:choose>
                        <c:when test="${sessionScope.username != null}">
                            <%-- compute key in JSP for current row --%>
                            <c:set var="rowKey" value="${fn:toLowerCase(m.title)}|${m.releaseYear}" />
                            <c:choose>
                                <c:when test="${myMovieKeys != null and myMovieKeys.contains(rowKey)}">
                                    <span class="text-muted">Owned</span>
                                </c:when>
                                <c:otherwise>
                                    <form action="${pageContext.request.contextPath}/AddToMyList" method="post" style="display:inline;">
                                        <input type="hidden" name="movieId" value="${m.movieId}" />
                                        <input type="hidden" name="returnUrl" value="<%= currentUrl %>" />
                                        <button class="btn btn-sm btn-primary" type="submit">Add to My List</button>
                                    </form>
                                </c:otherwise>
                            </c:choose>
                        </c:when>
                        <c:otherwise>
                            <span class="text-muted">Login to add</span>
                        </c:otherwise>
                        </c:choose>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </c:if>
</div>
</body>
</html>