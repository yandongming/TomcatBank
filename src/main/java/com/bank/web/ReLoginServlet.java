package com.bank.web;

import com.bank.exception.NoUserException;
import com.bank.exception.PasswordException;
import com.bank.service.LoginService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/relogin")
public class ReLoginServlet extends HttpServlet {

    LoginService loginService = new LoginService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        //获取前端传过来的数据
        String username = request.getParameter("username");
        String userpwd = request.getParameter("userpwd");

        try {
            loginService.login(username, userpwd);
            // 登录成功，跳转到主页
            response.sendRedirect(request.getContextPath() + "/mainbank.jsp");
        } catch (NoUserException e) {
            // 用户不存在
            request.setAttribute("errorMsg", "用户不存在，请检查用户名");
            request.setAttribute("activeSection", "welcome");
            request.getRequestDispatcher("/mainbank.jsp").forward(request, response);
        } catch (PasswordException e) {
            // 密码错误
            request.setAttribute("errorMsg", "密码错误，请重试");
            request.setAttribute("activeSection", "welcome");
            request.getRequestDispatcher("/mainbank.jsp").forward(request, response);
        }
    }
}
