<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<html>
<head>
    <title>Review Applications</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #eef2f7;
            margin: 0;
            padding: 20px;
        }

        h2 {
            color: #004080;
        }

        form {
            background-color: #fff;
            padding: 20px;
            border-radius: 8px;
            margin-bottom: 20px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.1);
            display: flex;
            flex-wrap: wrap;
            gap: 15px;
            align-items: center;
        }

        label {
            font-weight: bold;
            margin-right: 5px;
        }

        select, input[type="date"] {
            padding: 8px;
            border-radius: 5px;
            border: 1px solid #ccc;
        }

        button {
            padding: 10px 20px;
            background-color: #004080;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
        }

        button:hover {
            background-color: #0066cc;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            background-color: #fff;
            box-shadow: 0 2px 8px rgba(0,0,0,0.1);
        }

        th, td {
            padding: 12px 15px;
            border: 1px solid #ccc;
            text-align: left;
        }

        th {
            background-color: #004080;
            color: white;
        }

        tr:nth-child(even) {
            background-color: #f2f2f2;
        }

        a {
            padding: 5px 10px;
            background-color: #004080;
            color: white;
            text-decoration: none;
            border-radius: 4px;
        }

        a:hover {
            background-color: #0066cc;
        }
    </style>
</head>
<body>
<h2>Review Applications</h2>

<form action="${pageContext.request.contextPath}/hr/reviewApplications" method="get">
    <div>
        <label for="jobName">Job:</label>
        <select name="jobName" id="jobName">
            <option value="">All</option>
            <c:forEach var="job" items="${hrJobs}">
                <option value="${job.title}" <c:if test="${job.title == jobName}">selected</c:if>>${job.title}</option>
            </c:forEach>
        </select>
    </div>

    <div>
        <label for="status">Status:</label>
        <select name="status" id="status">
            <option value="">All</option>
            <c:forEach var="s" items="${allStatuses}">
                <option value="${s}" <c:if test="${s == status}">selected</c:if>>${s}</option>
            </c:forEach>
        </select>
    </div>

    <div>
        <label for="startDate">Start Date:</label>
        <input type="date" name="startDate" value="${startDate}" />
    </div>

    <div>
        <label for="endDate">End Date:</label>
        <input type="date" name="endDate" value="${endDate}" />
    </div>

    <div>
        <button type="submit">Filter</button>
    </div>
</form>

<table>
    <tr>
        <th>ID</th>
        <th>Candidate</th>
        <th>Job</th>
        <th>Status</th>
        <th>Application Date</th>
        <th>Action</th>
    </tr>
    <c:forEach var="app" items="${applications}">
        <tr>
            <td>${app.id}</td>
            <td>${app.candidate.name}</td>
            <td>${app.job.title}</td>
            <td>${app.status}</td>
            <td>
                <c:choose>
                    <c:when test="${app.applicationDate != null}">
                        <fmt:formatDate value="${app.applicationDate}" pattern="yyyy-MM-dd" />
                    </c:when>
                    <c:otherwise>
                        N/A
                    </c:otherwise>
                </c:choose>
            </td>
            <td><a href="${pageContext.request.contextPath}/hr/application/${app.id}">View / Assign</a></td>
        </tr>
    </c:forEach>
</table>
</body>
</html>
