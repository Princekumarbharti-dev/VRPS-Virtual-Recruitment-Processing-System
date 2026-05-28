<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>About VRPS</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f5f7fa;
            margin: 0;
            padding: 0;
        }

        .header {
            background-color: #004080;
            color: #fff;
            padding: 20px 0;
            text-align: center;
        }

        .container {
            width: 80%;
            margin: 50px auto;
            background-color: #fff;
            padding: 40px;
            box-shadow: 0px 4px 12px rgba(0,0,0,0.1);
            border-radius: 10px;
        }

        h1 {
            color: #004080;
            margin-bottom: 20px;
        }

        p {
            color: #555;
            font-size: 1.1em;
            line-height: 1.6em;
            margin-bottom: 20px;
        }

        ul {
            margin-left: 20px;
            color: #555;
        }

        a {
            color: #004080;
            text-decoration: none;
        }

        a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
    <div class="header">
        <h2>About VRPS</h2>
    </div>

    <div class="container">
        <h1>Virtusa Recruitment Portal Service (VRPS)</h1>
        <p>VRPS is a comprehensive recruitment portal built for Virtusa to streamline the hiring process from start to finish. It allows candidates, recruiters, and HR personnel to manage recruitment activities efficiently.</p>

        <h2>Key Features:</h2>
        <ul>
            <li>Candidate registration and profile management</li>
            <li>Job listings and application submission</li>
            <li>Interview scheduling and notifications</li>
            <li>Recruiter dashboard to track applications and candidate progress</li>
            <li>Admin controls for managing users, jobs, and recruitment workflows</li>
            <li>Analytics and reporting for recruitment metrics</li>
        </ul>

        <p>VRPS ensures a secure and user-friendly experience while providing transparency and efficiency in Virtusa's recruitment processes.</p>

        <p><a href="${pageContext.request.contextPath}/">Back to Home</a></p>
    </div>
</body>
</html>
