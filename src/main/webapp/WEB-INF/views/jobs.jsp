<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Job List</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f4f4;
            margin: 20px;
        }
        h2 {
            color: #333;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 15px;
            background-color: #fff;
        }
        table, th, td {
            border: 1px solid #ccc;
        }
        th {
            background-color: #003366;
            color: white;
            padding: 10px;
        }
        td {
            padding: 10px;
            text-align: left;
        }
        tr:nth-child(even) {
            background-color: #f2f2f2;
        }
        .message {
            color: green;
            font-weight: bold;
        }
        .post-job, .apply-btn, .disable-btn, .enable-btn {
            padding: 8px 12px;
            color: white;
            border-radius: 4px;
            text-decoration: none;
            margin-right: 5px;
        }
        .post-job { background-color: #28a745; }
        .post-job:hover { background-color: #218838; }
        .apply-btn { background-color: #007bff; }
        .apply-btn:hover { background-color: #0056b3; }
        .disable-btn { background-color: #dc3545; }
        .disable-btn:hover { background-color: #c82333; }
        .enable-btn { background-color: #28a745; }
        .enable-btn:hover { background-color: #218838; }
        .pagination { margin-top: 15px; }
        .pagination a, .pagination span {
            margin-right: 5px;
            padding: 5px 10px;
            border: 1px solid #ccc;
            border-radius: 4px;
            text-decoration: none;
            color: #333;
        }
        .pagination .current { font-weight: bold; background-color: #007bff; color: white; border-color: #007bff; }
    </style>
</head>
<body>

<h2>Available Jobs</h2>

<c:if test="${not empty message}">
    <p class="message">${message}</p>
</c:if>

<table>
    <tr>
        <th>Title</th>
        <th>Description</th>
        <th>Location</th>
        <th>Salary</th>
        <th>Posted By</th>
        <th>Action</th>
    </tr>

    <c:forEach var="job" items="${jobs}">
        <tr>
            <td>${job.title}</td>
            <td>${job.description}</td>
            <td>${job.location}</td>
            <td>${job.salary}</td>
            <td>${job.postedBy}</td>
            <td>
                <!-- Apply button for Candidates -->
                <c:if test="${sessionScope.loggedInUser != null
                             && sessionScope.loggedInUser.role == 'Candidate'}">
                    <a href="${pageContext.request.contextPath}/apply/${job.id}" class="apply-btn">Apply</a>
                </c:if>

                <!-- Enable/Disable buttons for HR -->
                <c:if test="${isHR != null && !viewOnly}">
                    <c:choose>
                        <c:when test="${job.openForApplication}">
                            <a href="${pageContext.request.contextPath}/hr/jobs/disable/${job.id}" class="disable-btn">Disable</a>
                        </c:when>
                        <c:otherwise>
                            <a href="${pageContext.request.contextPath}/hr/jobs/enable/${job.id}" class="enable-btn">Enable</a>
                        </c:otherwise>
                    </c:choose>
                </c:if>
            </td>
        </tr>
    </c:forEach>
</table>

<!-- Pagination -->
<c:if test="${totalPages > 1}">
    <div class="pagination">
        <c:forEach begin="1" end="${totalPages}" var="i">
            <c:choose>
                <c:when test="${i == currentPage}">
                    <span class="current">${i}</span>
                </c:when>
                <c:otherwise>
                    <a href="${pageContext.request.contextPath}/jobs?page=${i}">${i}</a>
                </c:otherwise>
            </c:choose>
        </c:forEach>
    </div>
</c:if>

<!-- Post Job button for HR -->
<c:if test="${isHR != null}">
    <a href="${pageContext.request.contextPath}/hr/postJob" class="post-job">Post a Job</a>
</c:if>

</body>
</html>
