<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>银行系统</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/app.css" />
    <style>
        h2{
            color: #ffffff;
            font-size: 36px;
            text-shadow: 2px 2px 4px #000000;
            margin-top: 20px;
            margin-bottom: 20px;
            text-align: center;
            font-weight: bold;
        }
    </style>
</head>
<body class="gradient-bg">

  <div class="counter">
      在线人数：<%= application.getAttribute("onlineCount") == null ? 0 : application.getAttribute("onlineCount") %>
  </div>

  <% String active = (String) request.getAttribute("activeSection"); if(active==null) active="welcome"; %>

  <div class="layout">
    <aside class="sidebar">
      <div class="sidebar-menu">
        <a class="btn <%= "welcome".equals(active) ? "active" : "" %>" href="#welcome">欢迎</a>
        <a class="btn <%= "save".equals(active) ? "active" : "" %>" href="#save">存钱</a>
        <a class="btn <%= "transfer".equals(active) ? "active" : "" %>" href="#transfer">转账</a>
        <a class="btn <%= "select".equals(active) ? "active" : "" %>" href="#select">查询账户</a>
        <a class="btn <%= "modify".equals(active) ? "active" : "" %>" href="#modify">修改密码</a>
        <a class="btn <%= "delete".equals(active) ? "active" : "" %>" href="#delete">注销账户</a>
        <a class="btn" href="${pageContext.request.contextPath}/login.html">重新登录</a>
      </div>
    </aside>

    <main class="content">
      <% String msgOk = (String) request.getAttribute("successMsg"); %>
      <% String msgErr = (String) request.getAttribute("errorMsg"); %>

      <section id="welcome" class="card <%= "welcome".equals(active) ? "active" : "" %>">
        <h2 class="title">欢迎来到银行系统</h2>
        <!-- Carousel: autoplay and clickable dots (pure CSS) -->
        <div class="carousel">
          <!-- radio controls -->
          <input type="radio" name="c" id="s1" style="display:none">
          <input type="radio" name="c" id="s2" style="display:none">
          <input type="radio" name="c" id="s3" style="display:none">
          <input type="radio" name="c" id="s4" style="display:none">
          <input type="radio" name="c" id="s5" style="display:none">
          <input type="radio" name="c" id="s6" style="display:none">

          <div class="slides">
            <div class="slide"><img src="${pageContext.request.contextPath}/image/service.png" alt="服务" /></div>
            <div class="slide"><img src="${pageContext.request.contextPath}/image/information.png" alt="资讯" /></div>
            <div class="slide"><img src="${pageContext.request.contextPath}/image/trade.png" alt="交易" /></div>
            <div class="slide"><img src="${pageContext.request.contextPath}/image/cooperate.png" alt="合作" /></div>
            <div class="slide"><img src="${pageContext.request.contextPath}/image/finance.png" alt="理财" /></div>
            <div class="slide"><img src="${pageContext.request.contextPath}/image/safe.png" alt="安全" /></div>
          </div>
          <div class="dots">
            <label class="dot" for="s1" tabindex="0" aria-label="图1"></label>
            <label class="dot" for="s2" tabindex="0" aria-label="图2"></label>
            <label class="dot" for="s3" tabindex="0" aria-label="图3"></label>
            <label class="dot" for="s4" tabindex="0" aria-label="图4"></label>
            <label class="dot" for="s5" tabindex="0" aria-label="图5"></label>
            <label class="dot" for="s6" tabindex="0" aria-label="图6"></label>
          </div>
        </div>
      </section>

      <section id="save" class="card <%= "save".equals(active) ? "active" : "" %>">
        <h2 class="title">存钱</h2>
        <form action="${pageContext.request.contextPath}/save" method="post" style="background:none;box-shadow:none;margin:0;padding:0">
          <input type="hidden" name="commit" value="true"/>
          <div>
            用户名：<input type="text" name="username" required />
          </div>
          <div>
            密码：<input type="password" name="userpwd" required />
          </div>
          <div>
            金额：<input type="number" name="money" step="0.01" min="0" required />
          </div>
          <button class="btn" type="submit">存入</button>
        </form>
      </section>

      <section id="transfer" class="card <%= "transfer".equals(active) ? "active" : "" %>">
        <h2 class="title">转账</h2>
        <form action="${pageContext.request.contextPath}/transfer" method="post" style="background:none;box-shadow:none;margin:0;padding:0">
          <input type="hidden" name="commit" value="true"/>
          <div>
            付款账户：<input type="text" name="fromAccount" required />
          </div>
          <div>
            收款账户：<input type="text" name="toAccount" required />
          </div>
          <div>
            金额：<input type="number" name="amount" step="0.01" min="0" required />
          </div>
          <button class="btn" type="submit">转账</button>
        </form>
      </section>

      <section id="select" class="card <%= "select".equals(active) ? "active" : "" %>">
        <h2 class="title">查询账户余额</h2>
        <form action="${pageContext.request.contextPath}/select" method="post" style="background:none;box-shadow:none;margin:0;padding:0">
          <div>
            账户名：<input type="text" name="account" required />
            <button class="btn" type="submit" name="commit" value="true">查询</button>
          </div>
          <div style="margin-top:12px">
            余额：<input type="text" readonly value="${requestScope.balance}" />
          </div>
        </form>
      </section>

      <section id="modify" class="card <%= "modify".equals(active) ? "active" : "" %>">
        <h2 class="title">修改密码</h2>
        <form action="${pageContext.request.contextPath}/modifyPassword" method="post" style="background:none;box-shadow:none;margin:0;padding:0">
          <input type="hidden" name="commit" value="true"/>
          <div>
            用户名：<input type="text" name="username" required />
          </div>
          <div>
            原密码：<input type="password" name="old" required />
          </div>
          <div>
            新密码：<input type="password" name="new" required />
          </div>
          <button class="btn" type="submit">提交</button>
        </form>
      </section>

      <section id="delete" class="card <%= "delete".equals(active) ? "active" : "" %>">
        <h2 class="title">注销账户</h2>
        <form action="${pageContext.request.contextPath}/deleteUser" method="post" style="background:none;box-shadow:none;margin:0;padding:0">
          <input type="hidden" name="commit" value="true"/>
          <div>
            用户名：<input type="text" name="username" required />
          </div>
          <div>
            密码：<input type="password" name="password" required />
          </div>
          <button class="btn" type="submit" style="background:#c0392b">确认注销</button>
        </form>
        <p style="margin-top:10px;color:#ffdddd">注意：账户一旦注销，将无法恢复。</p>
      </section>

      <% if (msgOk != null || msgErr != null) { %>
      <section id="messages" class="card active">
        <% if (msgOk != null) { %>
          <div style="color:#155724;background:#d4edda;border:1px solid #c3e6cb;padding:12px;border-radius:8px;"> <%= msgOk %> </div>
        <% } %>
        <% if (msgErr != null) { %>
          <div style="color:#721c24;background:#f8d7da;border:1px solid #f5c6cb;padding:12px;border-radius:8px;"> <%= msgErr %> </div>
        <% } %>
      </section>
      <% } %>

    </main>
  </div>

</body>
</html>
