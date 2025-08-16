package com.bank.web;

import com.bank.exception.EnrollUserException;
import com.bank.exception.HaveUserException;
import com.bank.exception.NoSamePassword;
import com.bank.service.EnrollService;
import com.bank.service.Transfer;
import com.bank.service.TransferService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/enroll")
public class EnrollServlet extends HttpServlet {
    Transfer transferService = new TransferService();
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        //获取前端传过来的数据
        String username = request.getParameter("username");
        String userpwd = request.getParameter("userpwd");
        String reuserpwd = request.getParameter("reuserpwd");
        String commit = request.getParameter("commit");

        if(commit != null){
            EnrollService enrollService = new EnrollService();

            try {
                enrollService.enroll(username, userpwd, reuserpwd);
                enrollService.getAccountDao().getSqlSession().commit();
                // 注册成功后跳转登录
                response.sendRedirect(request.getContextPath() + "/login.html");
            } catch (NoSamePassword e) {
                request.setAttribute("errorMsg", "两次密码不一致，请重新输入");
                request.getRequestDispatcher("/WEB-INF/jsp/error.jsp").forward(request, response);
                enrollService.getAccountDao().getSqlSession().rollback();
            } catch (EnrollUserException e) {
                request.setAttribute("errorMsg", "注册失败，请稍后再试");
                request.getRequestDispatcher("/WEB-INF/jsp/error.jsp").forward(request, response);
                enrollService.getAccountDao().getSqlSession().rollback();
            } catch (HaveUserException e) {
                request.setAttribute("errorMsg", "用户名已存在，请更换用户名");
                request.getRequestDispatcher("/WEB-INF/jsp/error.jsp").forward(request, response);
                enrollService.getAccountDao().getSqlSession().rollback();
            }


        }
    }
}
