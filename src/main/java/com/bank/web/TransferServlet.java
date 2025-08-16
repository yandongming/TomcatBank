package com.bank.web;

import com.bank.exception.MoneyNotEnoughException;
import com.bank.exception.NoToUserException;
import com.bank.exception.NoUserException;
import com.bank.exception.TransferException;
import com.bank.service.Transfer;
import com.bank.service.TransferService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/transfer")
public class TransferServlet extends HttpServlet {
    TransferService transferService = new TransferService();
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        //获取前端传过来的数据
        String fromAccount = request.getParameter("fromAccount");
        String toAccount = request.getParameter("toAccount");
        String commit = request.getParameter("commit");
        String amount = request.getParameter("amount");

        Double money = 0.0;

        try {
            money = Double.parseDouble(amount);
        } catch (NumberFormatException e) {
            request.setAttribute("errorMsg", "金额格式不正确");
            request.setAttribute("activeSection", "transfer");
            request.getRequestDispatcher("/mainbank.jsp").forward(request, response);
            return;
        }


        if(commit != null){
            //调用Service层处理数据
            try {
                transferService.transfer(fromAccount, toAccount, money);
                //提交事务
                transferService.getAccountDao().getSqlSession().commit();
                //调用视图层展示结果
                request.setAttribute("successMsg", "转账成功！");
                request.setAttribute("activeSection", "transfer");
                request.getRequestDispatcher("/mainbank.jsp").forward(request, response);
            } catch (MoneyNotEnoughException e) {
                request.setAttribute("errorMsg", "余额不足");
                request.setAttribute("activeSection", "transfer");
                request.getRequestDispatcher("/mainbank.jsp").forward(request, response);
                transferService.getAccountDao().getSqlSession().rollback();
            } catch (NoToUserException e) {
                request.setAttribute("errorMsg", "收款用户不存在");
                request.setAttribute("activeSection", "transfer");
                request.getRequestDispatcher("/mainbank.jsp").forward(request, response);
                transferService.getAccountDao().getSqlSession().rollback();
            } catch (TransferException e) {
                request.setAttribute("errorMsg", "转账失败，请稍后重试");
                request.setAttribute("activeSection", "transfer");
                request.getRequestDispatcher("/mainbank.jsp").forward(request, response);
                transferService.getAccountDao().getSqlSession().rollback();
            } catch (NoUserException e) {
                request.setAttribute("errorMsg", "付款用户不存在");
                request.setAttribute("activeSection", "transfer");
                request.getRequestDispatcher("/mainbank.jsp").forward(request, response);
                transferService.getAccountDao().getSqlSession().rollback();
            }
        }
    }
}