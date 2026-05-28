<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Manage Jobs</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f5f7fa; margin: 0; padding: 20px; }
        h2 { color: #004080; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th, td { border: 1px solid #ccc; padding: 10px; text-align: left; }
        th { background-color: #004080; color: #fff; }
        a.button { padding: 5px 10px; background-color: #004080; color: white; border-radius: 4px; text-decoration: none; margin-right: 5px; }
        a.button:hover { background-color: #0066cc; }
        span.disabled { color: red; font-weight: bold; }
        span.open { color: green; font-weight: bold; }
    </style>
</head>
<body>
<h2>Manage Jobs</h2>

<!-- Display success message -->
<c:if test="${not empty message}">
    <div style="padding: 10px; background-color: #d4edda; color: #155724; border: 1px solid #c3e6cb; margin-bottom: 15px; border-radius: 5px;">
        ${message}
    </div>
</c:if>

<!-- Display error message -->
<c:if test="${not empty error}">
    <div style="padding: 10px; background-color: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; margin-bottom: 15px; border-radius: 5px;">
        ${error}
    </div>
</c:if>

<a href="${pageContext.request.contextPath}/hr/postJob" class="button">Post New Job</a>

<table>
    <tr>
        <th>Job ID</th>
        <th>Title</th>
        <th>Description</th>
        <th>Location</th>
        <th>Salary</th>
        <th>Status</th>
        <th>Actions</th>
    </tr>

    <c:forEach var="job" items="${jobs}">
        <tr>
            <td>${job.id}</td>
            <td>${job.title}</td>
            <td>${job.description}</td>
            <td>${job.location}</td>
            <td>${job.salary}</td>

            <!-- Status -->
            <td>
                <c:choose>
                    <c:when test="${job.openForApplication}">
                        <span class="open">Open</span>
                    </c:when>
                    <c:otherwise>
                        <span class="disabled">Closed</span>
                    </c:otherwise>
                </c:choose>
            </td>

            <!-- Actions -->
            <td>
                <c:choose>
                    <c:when test="${job.openForApplication}">
                        <a href="${pageContext.request.contextPath}/hr/jobs/disable/${job.id}"
                           class="button"
                           onclick="return confirm('Are you sure you want to disable this job for applications?');">
                            Disable
                        </a>
                    </c:when>
                    <c:otherwise>
                        <a href="${pageContext.request.contextPath}/hr/jobs/enable/${job.id}"
                           class="button"
                           onclick="return confirm('Are you sure you want to enable this job for applications?');">
                            Enable
                        </a>
                    </c:otherwise>
                </c:choose>
            </td>
        </tr>
    </c:forEach>
</table>
</body>

</html>
