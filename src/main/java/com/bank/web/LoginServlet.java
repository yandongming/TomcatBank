package com.bank.web;

import com.bank.exception.NoUserException;
import com.bank.exception.PasswordException;
import com.bank.pojo.AccountUser;
import com.bank.service.LoginService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    LoginService loginService = new LoginService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        //获取前端传过来的数据
        String username = request.getParameter("username");
        String userpwd = request.getParameter("userpwd");
        String nologin = request.getParameter("rememberMe");
        String submit = request.getParameter("commit");

        if(submit != null) {
            boolean check = false;
            try {
                check = new LoginService().check(username, userpwd);
                //session会话域加用户名和密码，以及User对象用于在线人数统计
                HttpSession session = request.getSession();
                session.setAttribute("name",username);
                session.setAttribute("pwd",userpwd);
                //绑定User对象到Session，触发HttpSessionBindingListener事件
                AccountUser user = new AccountUser();
                user.setUser(username);
                user.setPassword(userpwd);
                session.setAttribute("user", user);
                //十天免登录功能
                if("true".equals(nologin)){
                    Cookie cookie1 = new Cookie("username",username);
                    Cookie cookie2 = new Cookie("password",userpwd);
                    int tenDays = 60 * 60 * 24 * 10;
                    cookie1.setMaxAge(tenDays);
                    cookie2.setMaxAge(tenDays);
                    String path = request.getContextPath().isEmpty()? "/" : request.getContextPath();
                    cookie1.setPath(path);
                    cookie2.setPath(path);
                    cookie1.setHttpOnly(true);
                    cookie2.setHttpOnly(true);
                    response.addCookie(cookie1);
                    response.addCookie(cookie2);
                    System.out.println("cookietrue");
                }
                response.sendRedirect(request.getContextPath()+"/mainbank.jsp");
            } catch (NoUserException e) {
                request.setAttribute("errorMsg", "用户不存在，请检查用户名");
                request.getRequestDispatcher("/WEB-INF/jsp/error.jsp").forward(request, response);
            } catch (PasswordException e) {
                request.setAttribute("errorMsg", "密码错误，请重试");
                request.getRequestDispatcher("/WEB-INF/jsp/error.jsp").forward(request, response);
            }
        }
    }
}
