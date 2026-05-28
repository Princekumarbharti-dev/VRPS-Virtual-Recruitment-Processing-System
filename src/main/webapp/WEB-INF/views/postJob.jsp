<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Post a Job</title>
    <style>
        body { font-family: Arial; background-color: #f4f4f4; margin: 20px; }
        form { background-color: #fff; padding: 20px; border-radius: 8px; width: 450px;
               box-shadow: 0 2px 5px rgba(0,0,0,0.2); }
        label { display: block; margin-top: 10px; font-weight: bold; }
        input[type="text"], textarea, select {
            width: 100%; padding: 8px; margin-top: 5px; border-radius: 4px; border: 1px solid #ccc;
        }
        textarea { height: 80px; resize: vertical; }
        input[type="submit"] {
            margin-top: 15px; padding: 10px;
            background-color: #007bff; color: white;
            border: none; border-radius: 4px; cursor: pointer;
        }
        input[type="submit"]:hover { background-color: #0056b3; }
        .message { color: red; font-weight: bold; margin-bottom: 10px; }
        .job-list { margin-top: 15px; display: inline-block; padding: 8px 12px;
                    background-color: #28a745; color: white; border-radius: 4px; text-decoration: none; }
        .job-list:hover { background-color: #218838; }
    </style>
</head>

<body>

<h2>Post a New Job</h2>

<c:if test="${not empty message}">
    <p class="message">${message}</p>
</c:if>

<form action="${pageContext.request.contextPath}/hr/postJob" method="post">

    <label for="title">Job Title:</label>
    <input type="text" id="title" name="title" required>

    <label for="description">Job Description:</label>
    <textarea id="description" name="description" required></textarea>

    <label for="location">Location:</label>
    <select id="location" name="location" required>
        <option value="">Select Location</option>
        <c:forEach var="loc" items="${locations}">
            <option value="${loc.city}">${loc.city}</option>
        </c:forEach>
    </select>

    <label for="salary">Salary:</label>
    <input type="text" id="salary" name="salary" required>

    <input type="submit" value="Post Job">
</form>

<a href="${pageContext.request.contextPath}/hr/allJobs" class="job-list">View All Jobs</a>

</body>
</html>
