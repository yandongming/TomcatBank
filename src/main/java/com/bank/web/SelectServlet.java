package com.bank.web;

import com.bank.exception.SelectNoUserException;
import com.bank.service.SelectService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/select")
public class SelectServlet extends HttpServlet {

    SelectService selectService = new SelectService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        //获取前端传过来的数据
        String account = request.getParameter("account");
        String commit = request.getParameter("commit");

        try {
            Double balancemoney = selectService.selectUser(account);
            request.setAttribute("balance", balancemoney);
            request.setAttribute("activeSection", "select");
            request.getRequestDispatcher("/mainbank.jsp").forward(request, response);
        } catch (SelectNoUserException e) {
            request.setAttribute("errorMsg", "用户不存在");
            request.setAttribute("activeSection", "select");
            request.getRequestDispatcher("/mainbank.jsp").forward(request, response);
        }

    }

}
