package com.bank.web;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/index")
public class IndexServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String login = request.getParameter("login");
        String enroll = request.getParameter("enroll");
        if (login != null) {
            response.sendRedirect(request.getContextPath() + "/login.html");
        } else if (enroll != null) {
            response.sendRedirect(request.getContextPath() + "/enroll.html");
        }
    }
}

