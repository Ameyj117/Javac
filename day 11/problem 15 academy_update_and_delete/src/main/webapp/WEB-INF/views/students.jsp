<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Students</title>
    <style>
        body { font: 16px system-ui, sans-serif; max-width: 1000px; margin: 3rem auto; padding: 0 1rem; color: #202633; }
        table { width: 100%; border-collapse: collapse; margin-top: 1.5rem; }
        th, td { border-bottom: 1px solid #ccd2dc; text-align: left; padding: .7rem; }
        form.inline { display: inline; }
        .error { padding: .8rem; color: #8b1e1e; background: #fff0f0; border: 1px solid #e4aaaa; }
    </style>
</head>
<body>
<h1>Students</h1>
<c:if test="${not empty error}"><p class="error" role="alert"><c:out value="${error}" /></p></c:if>
<form action="${pageContext.request.contextPath}/students" method="get">
    <label for="keyword">Search by name or course</label>
    <input type="search" id="keyword" name="keyword" value="<c:out value='${keyword}' />">
    <button type="submit">Search</button>
    <c:if test="${not empty keyword}"><a href="${pageContext.request.contextPath}/students">Clear</a></c:if>
</form>
<p><a href="${pageContext.request.contextPath}/register-form.jsp">Register another student</a></p>
<c:choose>
    <c:when test="${empty error and empty students and empty keyword}"><p>No students have registered yet.</p></c:when>
    <c:when test="${empty error and empty students and not empty keyword}"><p>No students match “<c:out value="${keyword}" />”.</p></c:when>
    <c:when test="${not empty students}">
        <table>
            <thead><tr><th>ID</th><th>Full name</th><th>Email</th><th>Age</th><th>Course</th><th>Actions</th></tr></thead>
            <tbody>
            <c:forEach var="student" items="${students}">
                <tr>
                    <td><c:out value="${student.studentId}" /></td>
                    <td><c:out value="${student.fullName}" /></td>
                    <td><c:out value="${student.email}" /></td>
                    <td><c:out value="${student.age}" /></td>
                    <td><c:out value="${student.course}" /></td>
                    <td>
                        <a href="${pageContext.request.contextPath}/student-form?id=${student.studentId}">Edit</a>
                        <form class="inline" method="post" action="${pageContext.request.contextPath}/student-delete">
                            <input type="hidden" name="id" value="<c:out value='${student.studentId}' />">
                            <button type="submit">Delete</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </c:when>
</c:choose>
</body>
</html>
