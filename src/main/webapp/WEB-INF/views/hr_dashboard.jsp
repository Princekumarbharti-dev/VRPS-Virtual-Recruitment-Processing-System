<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>HR Dashboard</title>
    <style>
        /* Logout button */
        .logout-btn {
            display: inline-flex;
            justify-content: center;
            align-items: center;
            width: 35px;
            height: 35px;
            background-color: #004080; /* Theme blue */
            border-radius: 5px;         /* Small rounded square */
            box-shadow: 0 2px 5px rgba(0,0,0,0.2);
            text-decoration: none;
            transition: transform 0.2s ease, box-shadow 0.2s ease;
            cursor: pointer;
        }

        .logout-btn:hover {
            transform: scale(1.1);       /* Slight zoom */
            box-shadow: 0 4px 10px rgba(0,0,0,0.3);
        }

        .logout-btn .icon {
            color: #ffffff;              /* White symbol */
            font-size: 18px;
            font-weight: bold;
            line-height: 1;
            font-family: monospace;
        }

        /* Body and container */
        body {
            font-family: Arial, sans-serif;
            background-color: #f5f7fa;
            margin:0;
            padding:0;
        }

        .container {
            max-width: 1000px;
            margin: 40px auto;
            padding: 20px;
            background:#fff;
            border-radius:10px;
            box-shadow:0 4px 12px rgba(0,0,0,0.1);
        }

        h2 {
            color: #004080;
            margin-bottom: 20px;
            display:flex;
            justify-content:space-between;
            align-items:center;
        }

        /* Navigation buttons */
        a.nav-btn {
            display:inline-block;
            text-decoration: none;
            margin-right: 10px;
            padding: 8px 12px;
            border-radius: 5px;
            color: #fff;
            background-color: #004080;
            transition: background-color 0.3s ease;
        }

        a.nav-btn:hover {
            background-color: #0066cc;
        }

    </style>
</head>
<body>
<div class="container">
    <h2>
        Welcome, ${loggedInUser.name} (HR)
        <a href="${pageContext.request.contextPath}/logout" class="logout-btn" title="Logout">
            <span class="icon">▐→</span>
        </a>
    </h2>

    <!-- Navigation -->
    <a href="${pageContext.request.contextPath}/hr/postJob" class="nav-btn">Post Job</a>
    <a href="${pageContext.request.contextPath}/hr/manageJobs" class="nav-btn">Manage Jobs</a>
    <a href="${pageContext.request.contextPath}/hr/reviewApplications" class="nav-btn">Review Applications</a>
    <a href="${pageContext.request.contextPath}/hr/viewCandidates" class="nav-btn">View Candidates</a>
</div>
</body>
</html>
