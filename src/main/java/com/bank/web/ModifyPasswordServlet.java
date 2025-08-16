package com.bank.web;

import com.bank.exception.ModifyException;
import com.bank.exception.PasswordException;
import com.bank.exception.SelectNoUserException;
import com.bank.service.ModifyService;
import com.bank.service.SelectService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/modifyPassword")
public class ModifyPasswordServlet extends HttpServlet {

    ModifyService modifyService = new ModifyService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        //获取前端传过来的数据
        String username = request.getParameter("username");
        String oldPassword = request.getParameter("old");
        String newPassword = request.getParameter("new");
        String commit = request.getParameter("commit");

        if(commit != null){
            try {
                modifyService.modify(username, oldPassword, newPassword);
                request.setAttribute("successMsg", "密码修改成功！");
                request.setAttribute("activeSection", "modify");
                request.getRequestDispatcher("/mainbank.jsp").forward(request, response);
                modifyService.getAccountDao().getSqlSession().commit();
            } catch (SelectNoUserException e) {
                request.setAttribute("errorMsg", "用户不存在");
                request.setAttribute("activeSection", "modify");
                request.getRequestDispatcher("/mainbank.jsp").forward(request, response);
                modifyService.getAccountDao().getSqlSession().rollback();
            } catch (ModifyException e) {
                request.setAttribute("errorMsg", "修改失败，请稍后重试");
                request.setAttribute("activeSection", "modify");
                request.getRequestDispatcher("/mainbank.jsp").forward(request, response);
                modifyService.getAccountDao().getSqlSession().rollback();
            } catch (PasswordException e) {
                request.setAttribute("errorMsg", "原密码错误");
                request.setAttribute("activeSection", "modify");
                request.getRequestDispatcher("/mainbank.jsp").forward(request, response);
                modifyService.getAccountDao().getSqlSession().rollback();
            }
        }


    }

}
