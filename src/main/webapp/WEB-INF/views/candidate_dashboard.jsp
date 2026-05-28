<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <meta charset="UTF-8">
    <title>Candidate Dashboard</title>

    <style>
        /* Reset and box-sizing */
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: Arial, sans-serif;
            background-color: #f5f6fa;
            overflow-x: hidden; /* Prevent horizontal scroll */
        }

        /* HEADER */
        .header {
            width: 100%;
            background-color: #40739e;
            padding: 15px 20px;
            color: white;
            display: flex;
            justify-content: space-between;
            align-items: center;
            box-shadow: 0px 2px 5px rgba(0,0,0,0.2);
        }

        .logo {
            font-size: 24px;
            font-weight: bold;
            letter-spacing: 1px;
        }

        .header-right {
            display: flex;
            align-items: center;
            gap: 15px;
        }

        .welcome-msg {
            font-size: 16px;
            font-weight: bold;
        }

        .profile-img {
            width: 45px;
            height: 45px;
            border-radius: 50%;
            border: 2px solid white;
            object-fit: cover;
            cursor: pointer;
            transition: transform 0.2s ease;
        }

        .profile-img:hover { transform: scale(1.1); }

        /* CONTENT */
        .content-wrapper {
            padding: 20px;
            max-width: 1200px;
            margin: auto;
        }

        h3 {
            margin-bottom: 10px;
            color: #2f3640;
        }

        /* TABLES */
        table {
            width: 100%;
            border-collapse: collapse;
            background-color: #fff;
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
            margin-bottom: 30px;
        }

        th, td {
            border: 1px solid #dcdde1;
            padding: 12px 15px;
            text-align: left;
            word-wrap: break-word; /* prevent overflow */
        }

        th {
            background-color: #40739e;
            color: #fff;
            font-weight: bold;
        }

        tr:nth-child(even) { background-color: #f1f2f6; }
        tr:hover { background-color: #e1e2e6; }

        input[type="submit"] {
            background-color: #44bd32;
            color: white;
            padding: 8px 16px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            font-weight: bold;
        }

        input[type="submit"]:hover { background-color: #2f9e21; }

        /* PROFILE POPUP */
        .popup-overlay {
            display: none;
            position: fixed;
            top: 0; left: 0;
            width: 100%; height: 100%;
            background: rgba(0,0,0,0.4);
            z-index: 998;
        }

        .profile-popup {
            display: none;
            position: fixed;
            top: 50%; left: 50%;
            transform: translate(-50%, -50%);
            background: white;
            width: 320px;
            max-width: 90%;
            padding: 25px;
            border-radius: 12px;
            box-shadow: 0 4px 20px rgba(0,0,0,0.3);
            z-index: 999;
        }

        .profile-popup h3 {
            margin-top: 0;
            color: #40739e;
            margin-bottom: 15px;
        }

        .close-btn {
            float: right;
            cursor: pointer;
            font-size: 22px;
            font-weight: bold;
        }

        .close-btn:hover { color: red; }

        .logout-btn {
            display: inline-block;
            background-color: #e84118;
            color: white;
            padding: 10px 18px;
            border-radius: 6px;
            text-decoration: none;
            font-weight: bold;
            transition: background 0.3s;
            margin-top: 15px;
        }

        .logout-btn:hover { background: #c23616; }

        /* RESPONSIVE */
        @media (max-width: 768px) {
            .header {
                flex-direction: column;
                align-items: flex-start;
                gap: 10px;
            }

            .header-right {
                gap: 10px;
            }

            .profile-popup {
                width: 90%;
            }
        }
    </style>
</head>

<body>

<!-- HEADER -->
<div class="header">
    <div class="logo">VRPS</div>
    <div class="header-right">
        <span class="welcome-msg">Welcome, ${loggedInUser.name}</span>
        <img src="${pageContext.request.contextPath}/assets/images/profile.jpg"
             onclick="document.getElementById('profilePopup').style.display='block';
                      document.getElementById('popupOverlay').style.display='block';"
             class="profile-img"
             alt="Profile">
    </div>
</div>

<!-- CONTENT -->
<div class="content-wrapper">

    <!-- POPUP -->
    <div class="popup-overlay" id="popupOverlay"
         onclick="document.getElementById('profilePopup').style.display='none';
                  document.getElementById('popupOverlay').style.display='none';"></div>

    <div class="profile-popup" id="profilePopup">
        <span class="close-btn"
              onclick="document.getElementById('profilePopup').style.display='none';
                       document.getElementById('popupOverlay').style.display='none';">×</span>
        <h3>My Profile</h3>
        <p><strong>Name:</strong> ${loggedInUser.name}</p>
        <p><strong>Email:</strong> ${loggedInUser.email}</p>
        <p><strong>Role:</strong> ${loggedInUser.role}</p>
        <a href="${pageContext.request.contextPath}/logout" class="logout-btn">Logout</a>
    </div>

    <!-- AVAILABLE JOBS -->
    <h3>Available Jobs</h3>
    <table>
        <tr>
            <th>Job Title</th>
            <th>Description</th>
            <th>Action</th>
        </tr>
        <c:forEach var="job" items="${jobs}">
            <c:set var="alreadyApplied" value="false" />
            <c:forEach var="app" items="${appliedJobs}">
                <c:if test="${app.job.id == job.id}">
                    <c:set var="alreadyApplied" value="true" />
                </c:if>
            </c:forEach>
            <tr>
                <td>${job.title}</td>
                <td>${job.description}</td>
                <td>
                    <c:choose>
                        <c:when test="${alreadyApplied}">
                            <span style="color:#e84118;font-weight:bold;">You already applied</span>
                        </c:when>
                        <c:otherwise>
                            <form action="${pageContext.request.contextPath}/candidates/apply-page" method="get">
                                <input type="hidden" name="jobId" value="${job.id}" />
                                <input type="submit" value="Apply" />
                            </form>
                        </c:otherwise>
                    </c:choose>
                </td>
            </tr>
        </c:forEach>
    </table>

    <!-- APPLIED JOBS -->
    <h3>My Applied Jobs</h3>
    <table>
        <tr>
            <th>Job Title</th>
            <th>Status</th>
        </tr>
        <c:forEach var="app" items="${appliedJobs}">
            <tr>
                <td>${app.job.title}</td>
                <td>${app.status}</td>
            </tr>
        </c:forEach>
    </table>

</div>
</body>
</html>
