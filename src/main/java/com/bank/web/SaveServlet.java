package com.bank.web;

import com.bank.exception.ModifyException;
import com.bank.exception.PasswordException;
import com.bank.exception.SelectNoUserException;
import com.bank.service.ModifyService;
import com.bank.service.SaveService;
import com.bank.service.SelectService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/save")
public class SaveServlet extends HttpServlet {

    SaveService saveService = new SaveService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        //获取前端传过来的数据
        String username = request.getParameter("username");
        String password = request.getParameter("userpwd");
        String commit = request.getParameter("commit");
        String save = request.getParameter("money");

        Double money = 0.0;

        try {
            money = Double.parseDouble(save);
        } catch (NumberFormatException e) {
            request.setAttribute("errorMsg", "金额格式不正确");
            request.setAttribute("activeSection", "save");
            request.getRequestDispatcher("/mainbank.jsp").forward(request, response);
            return;
        }


        if(commit != null){
            try {
                saveService.save(username, password, money);
                request.setAttribute("successMsg", "存款成功！");
                request.setAttribute("activeSection", "save");
                request.getRequestDispatcher("/mainbank.jsp").forward(request, response);
                saveService.getAccountDao().getSqlSession().commit();
            } catch (SelectNoUserException e) {
                request.setAttribute("errorMsg", "用户不存在");
                request.setAttribute("activeSection", "save");
                request.getRequestDispatcher("/mainbank.jsp").forward(request, response);
                saveService.getAccountDao().getSqlSession().rollback();
            } catch (ModifyException e) {
                request.setAttribute("errorMsg", "存款失败，请稍后重试");
                request.setAttribute("activeSection", "save");
                request.getRequestDispatcher("/mainbank.jsp").forward(request, response);
                saveService.getAccountDao().getSqlSession().rollback();
            } catch (PasswordException e) {
                request.setAttribute("errorMsg", "密码错误");
                request.setAttribute("activeSection", "save");
                request.getRequestDispatcher("/mainbank.jsp").forward(request, response);
                saveService.getAccountDao().getSqlSession().rollback();
            }
        }


    }

}