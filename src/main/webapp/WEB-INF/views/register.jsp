<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Register - VRPS</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #eef2f7;
            margin: 0;
            padding: 0;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }

        .container {
            background: #fff;
            padding: 40px;
            border-radius: 10px;
            box-shadow: 0 4px 15px rgba(0, 0, 0, 0.2);
            width: 400px;
            text-align: center;
        }

        h2 {
            color: #004080;
            margin-bottom: 30px;
        }

        input, select {
            width: 90%;
            padding: 12px;
            margin: 10px 0;
            border-radius: 5px;
            border: 1px solid #ccc;
            font-size: 14px;
        }

        button {
            width: 95%;
            padding: 12px;
            background-color: #004080;
            color: #fff;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            margin-top: 15px;
        }

        button:hover {
            background-color: #0066cc;
        }

        .message {
            color: green;
            font-weight: bold;
            margin-top: 10px;
        }

        .error {
            color: #cc0000;
            background: #ffe5e5;
            border: 1px solid #ffcccc;
            padding: 10px;
            border-radius: 5px;
            font-weight: bold;
            margin-bottom: 15px;
        }

        label {
            text-align: left;
            display: block;
            margin-left: 5%;
            margin-top: 10px;
            font-weight: bold;
        }
    </style>
</head>

<body>
<div class="container">

    <h2>Register to VRPS</h2>

    <!-- SUCCESS MESSAGE -->
    <c:if test="${not empty message}">
        <p class="message">${message}</p>
    </c:if>

    <!-- ERROR MESSAGE -->
    <c:if test="${not empty error}">
        <p class="error">${error}</p>
    </c:if>

    <!-- REGISTRATION FORM -->
    <form action="register" method="POST">

        <input type="text" name="name" placeholder="Full Name" required>

        <input type="email" name="email" placeholder="Email" required>

        <input type="password" name="password" placeholder="Password" required>

        <!-- EMPLOYEE ID FIELD ADDED HERE -->
        <input type="text" name="employeeId" placeholder="Employee ID (Only for HR / TECH)">

        <label>Role:</label>
        <select name="role" required>
            <option value="">-- Select Role --</option>

            <!-- Roles loaded dynamically from DB -->
            <c:forEach var="r" items="${roles}">
                <option value="${r.roleName}">${r.roleName}</option>
            </c:forEach>

        </select>

        <button type="submit">Register</button>
    </form>

</div>
</body>
</html>
