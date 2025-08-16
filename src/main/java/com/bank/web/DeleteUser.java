package com.bank.web;

import com.bank.exception.DeleteException;
import com.bank.exception.PasswordException;
import com.bank.exception.SelectNoUserException;
import com.bank.service.DeleteService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/deleteUser")
public class DeleteUser extends HttpServlet {

    DeleteService deleteService = new DeleteService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String commit = request.getParameter("commit");

        if(commit != null){

            try {
                deleteService.delete(username, password);
                deleteService.getAccountDao().getSqlSession().commit();
                // 删除成功后，清理Session并提示成功
                if(request.getSession(false) != null){
                    request.getSession(false).invalidate();
                }
                request.setAttribute("successMsg", "账户注销成功，请重新登录。");
                request.setAttribute("activeSection", "delete");
                request.getRequestDispatcher("/mainbank.jsp").forward(request, response);

            } catch (SelectNoUserException e) {
                request.setAttribute("errorMsg", "用户不存在");
                request.setAttribute("activeSection", "delete");
                request.getRequestDispatcher("/mainbank.jsp").forward(request, response);
                deleteService.getAccountDao().getSqlSession().rollback();
            } catch (DeleteException e) {
                request.setAttribute("errorMsg", "注销失败，请稍后重试");
                request.setAttribute("activeSection", "delete");
                request.getRequestDispatcher("/mainbank.jsp").forward(request, response);
                deleteService.getAccountDao().getSqlSession().rollback();
            } catch (PasswordException e) {
                request.setAttribute("errorMsg", "密码错误");
                request.setAttribute("activeSection", "delete");
                request.getRequestDispatcher("/mainbank.jsp").forward(request, response);
                deleteService.getAccountDao().getSqlSession().rollback();
            }

        }
    }

}
