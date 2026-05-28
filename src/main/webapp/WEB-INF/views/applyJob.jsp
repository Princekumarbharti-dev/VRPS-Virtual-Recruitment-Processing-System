<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Apply for Job</title>
    <style>
        body { font-family: Arial; background-color: #f4f4f4; margin: 20px; }
        h2 { color: #333; }
        form { background-color: #fff; padding: 20px; border-radius: 6px; width: 500px;
               box-shadow: 0 2px 5px rgba(0,0,0,0.2); }
        label { display: block; margin-top: 10px; font-weight: bold; }
        input[type="text"], textarea, select { width: 100%; padding: 8px; margin-top: 5px;
                                               border-radius: 4px; border: 1px solid #ccc; box-sizing: border-box; }
        textarea { resize: vertical; height: 80px; }
        input[type="submit"] { margin-top: 15px; padding: 10px 15px; background-color: #007bff;
                               color: white; border: none; border-radius: 4px; cursor: pointer; }
        input[type="submit"]:hover { background-color: #0056b3; }
        .message { color: green; font-weight: bold; margin-bottom: 15px; }
        .skills-checkbox label { font-weight: normal; display: inline-block; margin-right: 10px; }
    </style>
</head>
<body>
<h2>Apply for Job: ${job.title}</h2>

<c:if test="${not empty message}">
    <p class="message">${message}</p>
</c:if>

<form action="${pageContext.request.contextPath}/candidates/apply" method="post">
    <input type="hidden" name="jobId" value="${job.id}"/>

    <label for="resumeText">Resume / Description:</label>
    <textarea id="resumeText" name="resumeText" required></textarea>

    <!-- Additional Candidate Details -->
    <label for="college">College:</label>
    <select id="college" name="college" required>
        <option value="">--Select College--</option>
        <option value="CVR">CVR</option>
        <option value="MLRIT">MLRIT</option>
        <option value="IARE">IARE</option>
        <option value="Anurag">Anurag</option>
        <option value="Vignan">Vignan</option>
        <option value="GRIET">GRIET</option>
        <option value="OU">OU</option>
    </select>

    <label for="branch">Branch:</label>
    <select id="branch" name="branch" required>
        <option value="">--Select Branch--</option>
        <option value="CSE">CSE</option>
        <option value="CSE-AIML">CSE-AIML</option>
        <option value="ECE">ECE</option>
        <option value="EEE">EEE</option>
        <option value="MECH">MECH</option>
    </select>

    <label for="passedOutYear">Passed Out Year:</label>
    <input type="text" id="passedOutYear" name="passedOutYear" required/>

    <label for="noticePeriod">Notice Period (months):</label>
    <input type="text" id="noticePeriod" name="noticePeriod" required/>

    <label for="cgpa">CGPA:</label>
    <input type="text" id="cgpa" name="cgpa" required/>

    <label>Skills:</label>
    <div class="skills-checkbox">
        <label><input type="checkbox" name="skills" value="Java"/> Java</label>
        <label><input type="checkbox" name="skills" value="Python"/> Python</label>
        <label><input type="checkbox" name="skills" value="Spring"/> Spring</label>
        <label><input type="checkbox" name="skills" value="Hibernate"/> Hibernate</label>
        <label><input type="checkbox" name="skills" value="React"/> React</label>
    </div>

    <label for="prevOrg">Previously Worked Organization (Optional):</label>
    <input type="text" id="prevOrg" name="prevOrg"/>

    <input type="submit" value="Apply Now"/>
</form>
</body>
</html>
