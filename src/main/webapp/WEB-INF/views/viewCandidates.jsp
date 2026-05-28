<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>View Users</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f5f7fa; margin:0; padding:0; }
        .container { max-width: 1000px; margin: 40px auto; padding: 20px; background:#fff;
            border-radius:10px; box-shadow:0 4px 12px rgba(0,0,0,0.1);}
        h2 { color: #004080; margin-bottom: 10px; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th, td { border: 1px solid #ccc; padding: 10px; }
        th { background-color: #004080; color: white; }
        select { padding: 6px 10px; border-radius: 4px; margin-right: 10px; }
        input[type="submit"] {
            padding: 6px 12px;
            border-radius: 4px;
            background-color: #004080;
            color: white;
            border: none;
            cursor: pointer;
        }
        input[type="submit"]:hover { background-color: #0066cc; }
    </style>
</head>
<body>
<div class="container">

    <h2>View Users</h2>

    <!-- Filter Dropdown -->
    <form method="get" action="${pageContext.request.contextPath}/hr/viewCandidates">
        <label for="filter">Select Employee Type:</label>
        <select name="filter" id="filter">
            <option value="all" ${filter == 'all' ? 'selected' : ''}>All Users</option>
            <option value="Candidate" ${filter == 'Candidate' ? 'selected' : ''}>Candidates</option>
            <option value="HR" ${filter == 'HR' ? 'selected' : ''}>HR Employees</option>
            <option value="TECH" ${filter == 'TECH' ? 'selected' : ''}>Tech Employees</option>
        </select>
        <input type="submit" value="Filter">
    </form>

    <!-- Users Table -->
    <table>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Role</th>
          <!-- <th>Status</th>-->
        </tr>

        <c:forEach var="user" items="${users}">
            <tr>
                <td>${user.id}</td>
                <td>${user.name}</td>
                <td>${user.email}</td>
                <td>${user.role}</td>
               <!-- <td>${user.status}</td>-->
            </tr>
        </c:forEach>
    </table>

    <br>
    <a href="${pageContext.request.contextPath}/hr/dashboard">Back to Dashboard</a>

</div>
</body>
</html>
