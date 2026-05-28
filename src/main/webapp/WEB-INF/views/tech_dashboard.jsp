<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <meta charset="UTF-8">
    <title>Tech Dashboard</title>
    <style>
        body { font-family: Arial; background: #f4f4f4; padding: 20px; }
        table { width: 100%; border-collapse: collapse; background: white; margin-top: 20px; }
        th, td { padding: 12px; border: 1px solid #ccc; }
        th { background: #004080; color: white; }
        a.button { padding: 6px 12px; background: #007bff; color: white; text-decoration: none; border-radius: 5px; }
        a.button:hover { background: #0056b3; }
        .logout-btn { float: right; width: 35px; height: 35px; background-color: #004080; border-radius: 5px; text-decoration: none; display: inline-flex; justify-content: center; align-items: center; }
        .logout-btn .icon { color: #fff; font-size: 18px; font-weight: bold; line-height: 1; font-family: monospace; }
    </style>
</head>
<body>
<h2>
    Welcome, ${loggedInUser.name} (Tech Employee)
    <a href="${pageContext.request.contextPath}/logout" class="logout-btn" title="Logout">
        <span class="icon">▐→</span>
    </a>
</h2>

<h3>Assigned Applications</h3>
<table>
    <tr>
        <th>Candidate</th>
        <th>Job</th>
        <th>Current Stage</th>
        <th>Status</th>

        <th>Action</th>
    </tr>
    <c:forEach var="assignment" items="${assignments}">
        <tr>
            <td>${assignment.application.candidate.name}</td>
            <td>${assignment.application.job.title}</td>
            <td>Stage ${assignment.stageIndex + 1}</td>
            <td>${assignment.status}</td>

            <td>
                <a class="button" href="${pageContext.request.contextPath}/tech/application/${assignment.application.id}">
                    Review / Update
                </a>
            </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>
