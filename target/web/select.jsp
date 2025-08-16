<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <title>银行业务</title>
    <link rel="stylesheet" href="css/app.css" />
</head>
<body class="gradient-bg" align="center">
    <div class="card">
    <h2>查询账户余额</h2>
    <form action="select" method="post" style="background:none;box-shadow:none;height:auto;width:auto;margin:0">
        <label for="account">请输入账户名：</label>
        <input type="text" id="account" name="account" required>
        <button class="btn" type="submit" name="commit">查询</button>
        <br>
        <label for="account">账户名余额：</label>
        <input type="text" id="balance" name="balance" readonly value="${balance}">
    </form>
    </div>
</body>
</html>