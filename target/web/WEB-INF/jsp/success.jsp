<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>操作成功</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/app.css" />
</head>
<body class="gradient-bg">
<div class="card">
    <h2>成功</h2>
    <hr/>
    <p>${requestScope.successMsg}</p>
    <div style="text-align:center;margin-top:20px">
        <a class="btn" href="${pageContext.request.contextPath}/mainbank.jsp">返回主页</a>
    </div>
</div>
</body>
</html>
