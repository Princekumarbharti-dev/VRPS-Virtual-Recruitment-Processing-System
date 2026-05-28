<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Review Application</title>
    <style>
        body { font-family: Arial; padding: 20px; }
        textarea { width: 100%; height: 70px; }
        select { width: 100%; padding: 6px; }
        button {
            padding: 10px 20px;
            background: #007bff;
            color: white;
            border: none;
            margin-top: 10px;
        }
    </style>
</head>

<body>

<h2>Review Application for: ${app.candidate.name}</h2>
<h3>Job: ${app.job.title}</h3>

<form action="${pageContext.request.contextPath}/tech/updateStages" method="post">

    <input type="hidden" name="applicationId" value="${app.id}" />

    <h3>Stage 1</h3>
    <select name="stage1Status">
        <option ${app.stage1Status == 'Pending' ? 'selected':''}>Pending</option>
        <option ${app.stage1Status == 'Qualified' ? 'selected':''}>Qualified</option>
        <option ${app.stage1Status == 'Disqualified' ? 'selected':''}>Disqualified</option>
    </select>
    <textarea name="stage1Review">${app.stage1Review}</textarea>

    <h3>Stage 2</h3>
    <select name="stage2Status">
        <option ${app.stage2Status == 'Pending' ? 'selected':''}>Pending</option>
        <option ${app.stage2Status == 'Qualified' ? 'selected':''}>Qualified</option>
        <option ${app.stage2Status == 'Disqualified' ? 'selected':''}>Disqualified</option>
    </select>
    <textarea name="stage2Review">${app.stage2Review}</textarea>

    <h3>Stage 3</h3>
    <select name="stage3Status">
        <option ${app.stage3Status == 'Pending' ? 'selected':''}>Pending</option>
        <option ${app.stage3Status == 'Qualified' ? 'selected':''}>Qualified</option>
        <option ${app.stage3Status == 'Disqualified' ? 'selected':''}>Disqualified</option>
    </select>
    <textarea name="stage3Review">${app.stage3Review}</textarea>

    <h3>Stage 4</h3>
    <select name="stage4Status">
        <option ${app.stage4Status == 'Pending' ? 'selected':''}>Pending</option>
        <option ${app.stage4Status == 'Qualified' ? 'selected':''}>Qualified</option>
        <option ${app.stage4Status == 'Disqualified' ? 'selected':''}>Disqualified</option>
    </select>
    <textarea name="stage4Review">${app.stage4Review}</textarea>

    <h3>Stage 5</h3>
    <select name="stage5Status">
        <option ${app.stage5Status == 'Pending' ? 'selected':''}>Pending</option>
        <option ${app.stage5Status == 'Qualified' ? 'selected':''}>Qualified</option>
        <option ${app.stage5Status == 'Disqualified' ? 'selected':''}>Disqualified</option>
    </select>
    <textarea name="stage5Review">${app.stage5Review}</textarea>

    <button type="submit">Save Updates</button>

</form>

</body>
</html>
