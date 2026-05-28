<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Tech Dashboard - Application Review</title>
    <style>
        /* General body */
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f4f4;
            margin: 0;
            padding: 0;
        }

        /* Main container */
        .container {
            width: 80%;
            max-width: 900px;
            margin: 30px auto;
            background-color: #fff;
            padding: 20px 30px;
            border-radius: 8px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.2);
        }

        h2, h3 {
            color: #333;
            margin-bottom: 15px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-bottom: 25px;
        }

        th, td {
            text-align: left;
            padding: 10px 12px;
            border: 1px solid #ddd;
        }

        th {
            background-color: #f0f0f0;
            color: #555;
        }

        tr:nth-child(even) {
            background-color: #fafafa;
        }

        .resume {
            background: #f9f9f9;
            border: 1px solid #ddd;
            padding: 12px;
            border-radius: 4px;
            white-space: pre-wrap;
            margin-bottom: 25px;
        }

        form {
            margin-top: 10px;
        }

        select, input[type="text"] {
            width: 100%;
            padding: 10px;
            margin-top: 6px;
            margin-bottom: 12px;
            border: 1px solid #ccc;
            border-radius: 4px;
            box-sizing: border-box;
        }

        button {
            padding: 10px 20px;
            background-color: #007bff;
            color: white;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }

        button:hover {
            background-color: #0056b3;
        }

        .message {
            color: green;
            font-weight: bold;
            margin-bottom: 15px;
        }
    </style>
</head>
<body>
<div class="container">

    <h2>Application Details</h2>
    <table>
        <tr><th>Candidate</th><td>${application.candidate.name}</td></tr>
        <tr><th>Job</th><td>${application.job.title}</td></tr>
        <tr><th>Status</th><td>${application.status}</td></tr>
        <tr><th>College</th><td>${application.college}</td></tr>
        <tr><th>Branch</th><td>${application.branch}</td></tr>
        <tr><th>Passed Out Year</th><td>${application.passedOutYear}</td></tr>
        <tr><th>Notice Period</th><td>${application.noticePeriod} months</td></tr>
        <tr><th>CGPA</th><td>${application.cgpa}</td></tr>
        <tr><th>Skills</th><td>${application.skills}</td></tr>
        <tr><th>Previous Organization</th><td>${application.prevOrg}</td></tr>
    </table>

    <h3>Resume</h3>
    <div class="resume">${application.resumeText}</div>

    <h3>Stage Assignments</h3>
    <table>
        <tr>
            <th>Stage</th>
            <th>Tech Employee</th>
            <th>Status</th>
            <th>Review</th>
            <th>Assigned By</th>
            <th>Action</th>
        </tr>
        <c:forEach var="sa" items="${assignments}">
            <tr>
                <td>Stage ${sa.stageIndex + 1}</td>
                <td>${sa.techEmployee.name}</td>
                <td>${sa.status}</td>
                <td>${sa.reviewComments}</td>
                <td>${sa.assignedBy.name}</td>
                <td>
                    <c:if test="${myAssignment != null && sa.id == myAssignment.id}">
                        <form action="${pageContext.request.contextPath}/tech/application/update" method="post">
                            <input type="hidden" name="assignmentId" value="${sa.id}" />

                            <label>Update Status:</label>
                            <select name="stageStatus" required>
                                <c:forEach var="status" items="${allStatuses}">
                                    <option value="${status}" <c:if test="${status eq sa.status}">selected</c:if>>
                                        ${status}
                                    </option>
                                </c:forEach>
                            </select>

                            <label>Add Review:</label>
                            <input type="text" name="stageReview" placeholder="Add review" value="${sa.reviewComments}" />

                            <button type="submit">Update</button>
                        </form>
                    </c:if>
                </td>
            </tr>
        </c:forEach>
    </table>

</div>
</body>
</html>
