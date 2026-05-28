<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>View Application</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f4f4f4; margin: 20px; }
        .container { background: white; padding: 20px; border-radius: 8px; width: 750px; box-shadow: 0 2px 5px rgba(0,0,0,0.2); }
        h2, h3 { color: #333; margin-bottom: 10px; }
        table { width: 100%; border-collapse: collapse; margin-bottom: 20px; }
        th, td { text-align: left; padding: 8px 12px; border: 1px solid #ccc; }
        th { background-color: #f0f0f0; width: 200px; color: #555; }
        .resume { background: #f9f9f9; border: 1px solid #ddd; padding: 10px; border-radius: 4px; margin-bottom: 20px; white-space: pre-wrap; }
        form { margin-top: 20px; }
        select, input[type="text"] { width: 100%; padding: 10px; margin-top: 5px; border: 1px solid #ccc; border-radius: 4px; }
        button { margin-top: 10px; padding: 10px 20px; background: #007bff; color: white; border: none; border-radius: 4px; cursor: pointer; }
        button:hover { background: #0056b3; }
        .message { margin-top: 15px; color: green; font-weight: bold; }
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
        </tr>
        <c:forEach var="sa" items="${stageAssignments}">
            <tr>
                <td>Stage ${sa.stageIndex + 1}</td>
                <td>${sa.techEmployee.name}</td>
                <td>${sa.status}</td>
                <td>${sa.reviewComments}</td>
                <td>${sa.assignedBy.name}</td>
            </tr>
        </c:forEach>
    </table>

    <!-- Section for assigning new stages -->
    <h3>Assign to Tech Employee</h3>
    <c:if test="${not empty techEmployees}">
        <form action="${pageContext.request.contextPath}/hr/application/assign" method="post">
            <input type="hidden" name="applicationId" value="${application.id}" />

            <label>Select Stage:</label>
            <select name="stageIndex" required>
                <c:forEach var="i" begin="0" end="4"> <!-- replace 4 with total stages-1 -->
                    <option value="${i}">Stage ${i + 1}</option>
                </c:forEach>
            </select>

            <label>Select Tech Employee:</label>
            <select name="techEmployeeId" required>
                <c:forEach var="t" items="${techEmployees}">
                    <option value="${t.id}">${t.name}</option>
                </c:forEach>
            </select>

            <button type="submit">Assign</button>
        </form>
    </c:if>

    <!-- Final HR Decision Section -->
<h3>Final Decision</h3>
<form action="${pageContext.request.contextPath}/hr/application/finalDecision" method="post">
    <input type="hidden" name="applicationId" value="${application.id}" />

    <label>Decision:</label>
    <select name="finalStatus" required>
        <option value="Selected" <c:if test="${application.status eq 'Selected'}">selected</c:if>>Selected</option>
        <option value="Not Selected" <c:if test="${application.status eq 'Not Selected'}">selected</c:if>>Not Selected</option>
    </select>

    <button type="submit">Update Status</button>
</form>

</div>
</body>
</html>
