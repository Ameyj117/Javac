<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Student unavailable</title>
    <style>
        body { font: 16px system-ui, sans-serif; max-width: 620px; margin: 3rem auto; padding: 0 1rem; color: #202633; }
        .error { padding: .8rem; color: #8b1e1e; background: #fff0f0; border: 1px solid #e4aaaa; }
    </style>
</head>
<body>
<h1>Student unavailable</h1>
<p class="error" role="alert"><c:out value="${error}" /></p>
<p><a href="${pageContext.request.contextPath}/students">Return to the student list</a></p>
</body>
</html>
