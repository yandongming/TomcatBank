package com.bank.web;

import com.sun.net.httpserver.HttpsServer;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/mainbank")
public class MainBankServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //获取前端传过来的数据
        String save = request.getParameter("save");
        String transfer = request.getParameter("transfer");
        String selectOne = request.getParameter("selectOne");
        String modify = request.getParameter("modify");
        String delete = request.getParameter("delete");

        if (save != null) {
            response.sendRedirect(request.getContextPath() + "/SaveMoney.html");
        }
        else if(transfer != null){
            response.sendRedirect(request.getContextPath() + "/transfer.html");
        }else if(selectOne != null){
            response.sendRedirect(request.getContextPath() + "/select.jsp");
        }else if(modify != null){
            response.sendRedirect(request.getContextPath() + "/modifyPassword.html");
        }else if(delete != null){
            response.sendRedirect(request.getContextPath() + "/delete.html");
        }
    }

}
