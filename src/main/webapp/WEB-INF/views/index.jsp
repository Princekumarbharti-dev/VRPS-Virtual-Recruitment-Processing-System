<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>VRPS - Virtusa Recruitment Portal Service</title>

    <!-- Google Fonts -->
    <link href="https://fonts.googleapis.com/css2?family=Playfair+Display:wght@700&family=Roboto:wght@400;700&display=swap" rel="stylesheet">

    <style>
        body {
            margin: 0;
            font-family: 'Roboto', Arial, sans-serif;
            background: #f0f2f5;
        }

        /* HEADER */
        .header {
            background: #003366;
            color: white;
            padding: 15px 20px;
            display: flex;
            align-items: center;
            position: relative;
        }

        /* LOGO */
        .header img {
            height: 50px;
            margin-right: 20px;
        }

        /* CENTER TEXT */
        .header-title {
            position: absolute;
            left: 50%;
            transform: translateX(-50%);
            text-align: center;
        }

        .header-title h1 {
            font-family: 'Playfair Display', serif;
            font-size: 32px;
            margin: 0;
        }

        .header-title p {
            font-family: 'Roboto', sans-serif;
            font-size: 14px;
            margin: 0;
            letter-spacing: 1px;
        }

        /* MAIN CONTENT */
        .content {
            padding: 50px 20px;
            text-align: center;
        }

        .content h2 {
            font-family: 'Playfair Display', serif;
            color: #003366;
            font-size: 32px;
            margin-bottom: 20px;
        }

        .content p {
            color: #555;
            font-size: 18px;
            max-width: 800px;
            margin: auto;
            line-height: 1.6;
        }

        /* NAV BUTTONS */
        .nav-buttons {
            margin: 40px 0 20px 0;
            display: flex;
            justify-content: center;
            gap: 20px;
            flex-wrap: wrap;
        }

        .nav-buttons a {
            text-decoration: none;
            padding: 12px 25px;
            background-color: #003366;
            color: white;
            border-radius: 6px;
            font-weight: bold;
            transition: 0.3s;
        }

        .nav-buttons a:hover {
            background-color: #004080;
        }

        /* FEATURE CARDS */
        .features {
            display: flex;
            justify-content: center;
            gap: 30px;
            flex-wrap: wrap;
            margin-top: 20px;
        }

        .feature-card {
            background: white;
            width: 300px;
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0 4px 12px rgba(0,0,0,0.1);
            text-align: center;
            transition: 0.3s;
        }

        .feature-card:hover {
            transform: translateY(-8px);
            box-shadow: 0 6px 18px rgba(0,0,0,0.15);
        }

        .feature-card img {
            width: 120px;
            height: 120px;
            object-fit: cover;
            margin-bottom: 15px;
            border-radius: 10px;
        }

        .feature-card h3 {
            color: #003366;
            margin-bottom: 10px;
        }

        .feature-card p {
            font-size: 16px;
            color: #555;
            line-height: 1.5;
        }

        /* FOOTER */
        .footer {
            text-align: center;
            padding: 20px;
            background: #003366;
            color: white;
            font-size: 14px;
        }

        /* RESPONSIVE */
        @media(max-width: 960px){
            .features {
                flex-direction: column;
                align-items: center;
            }
            .header-title h1 {
                font-size: 28px;
            }
        }
    </style>
</head>
<body>

<!-- HEADER -->
<div class="header">
    <img src="${pageContext.request.contextPath}/assets/images/VirtusaLogo.jpg" alt="Virtusa Logo">
    <div class="header-title">
        <h1>VIRTUSA</h1>
        <p>----Engineering First----</p>
    </div>
</div>

<!-- MAIN CONTENT -->
<div class="content">
    <h2>Welcome to VRPS</h2>
    <p>
        Virtusa Recruitment Portal Service provides a seamless platform for applicants to
        explore career opportunities at Virtusa. Discover roles, apply easily, and join a company
        known for innovation and excellence in digital engineering.
    </p>

    <!-- NAV BUTTONS -->
    <div class="nav-buttons">
        <a href="${pageContext.request.contextPath}/about">About</a>
        <a href="${pageContext.request.contextPath}/login">Login</a>
        <a href="${pageContext.request.contextPath}/register">Register</a>
        <a href="${pageContext.request.contextPath}/jobs">Jobs</a>
    </div>

    <!-- FEATURES SECTION -->
    <div class="features">

        <div class="feature-card">
            <img src="${pageContext.request.contextPath}/assets/images/CareerDevelopment.jpg" alt="Career Growth">
            <h3>Career Growth</h3>
            <p>
                Virtusa offers unmatched opportunities to learn, grow, and excel in your professional journey.
            </p>
        </div>

        <div class="feature-card">
            <img src="${pageContext.request.contextPath}/assets/images/CollaborativeCulture.jpg" alt="Collaborative Culture">
            <h3>Collaborative Culture</h3>
            <p>
                Work with talented teams that believe in innovation, teamwork, and continuous learning.
            </p>
        </div>

        <div class="feature-card">
            <img src="${pageContext.request.contextPath}/assets/images/InnovativeCulture.jpg" alt="Innovation Driven">
            <h3>Innovation Driven</h3>
            <p>
                Be part of cutting-edge projects and create solutions for the future.
            </p>
        </div>

    </div>
</div>

<!-- FOOTER -->
<div class="footer">
    &copy; 2025 Virtusa. All Rights Reserved.
</div>

</body>
</html>
