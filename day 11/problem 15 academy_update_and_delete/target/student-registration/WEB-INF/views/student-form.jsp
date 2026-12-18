<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Edit student</title>
    <style>
        body { font: 16px system-ui, sans-serif; max-width: 620px; margin: 3rem auto; padding: 0 1rem; color: #202633; }
        label { display: block; margin: 1rem 0 .3rem; font-weight: 600; }
        input { box-sizing: border-box; width: 100%; padding: .65rem; font: inherit; }
        button { margin-top: 1.25rem; padding: .7rem 1.1rem; font: inherit; cursor: pointer; }
        .error { padding: .8rem; color: #8b1e1e; background: #fff0f0; border: 1px solid #e4aaaa; }
    </style>
</head>
<body>
<h1>Edit student</h1>
<c:if test="${not empty error}"><p class="error" role="alert"><c:out value="${error}" /></p></c:if>
<form method="post" action="${pageContext.request.contextPath}/student-update">
    <input type="hidden" name="id" value="<c:out value='${student.studentId}' />">
    <label for="fullName">Full name</label>
    <input id="fullName" name="fullName" type="text" maxlength="255" required value="<c:out value='${fullName != null ? fullName : student.fullName}' />">
    <label for="email">Email</label>
    <input id="email" name="email" type="email" maxlength="255" required value="<c:out value='${email != null ? email : student.email}' />">
    <label for="age">Age</label>
    <input id="age" name="age" type="number" min="15" max="100" required value="<c:out value='${age != null ? age : student.age}' />">
    <label for="course">Course</label>
    <input id="course" name="course" type="text" maxlength="255" required value="<c:out value='${course != null ? course : student.course}' />">
    <button type="submit">Save changes</button>
</form>
<p><a href="${pageContext.request.contextPath}/students">Back to students</a></p>
</body>
</html>
