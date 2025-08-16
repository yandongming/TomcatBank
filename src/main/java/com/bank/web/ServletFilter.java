package com.bank.web;

import com.bank.exception.NoUserException;
import com.bank.exception.PasswordException;
import com.bank.service.LoginService;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.io.IOException;
import javax.servlet.http.Cookie;

@WebFilter(value={"/mainbank", "/mainbank.jsp", "/mainbank.html",
        "/save", "/transfer", "/modifyPassword", "/select", "/deleteUser",
        "/SaveMoney.html", "/transfer.html", "/modifyPassword.html", "/delete.html"}) // 只拦截必要的请求
public class ServletFilter implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        HttpSession session = request.getSession(false);
        String name = null;
        String pwd = null;
        boolean authenticated = false;
        if(session != null){
            name = (String)session.getAttribute("name");
            pwd = (String)session.getAttribute("pwd");
            if(name != null && pwd != null){
                try {
                    authenticated = new LoginService().check(name, pwd);
                } catch (NoUserException | PasswordException e) {
                    session.invalidate();
                }
            }
        }

        String servletPath = request.getServletPath();
        // 放行的公共资源（静态资源、登录与注册页面/接口）
        boolean isPublic = "/index".equals(servletPath) || "/login".equals(servletPath)
                || "/index.html".equals(servletPath) || "/enroll".equals(servletPath) || "/enroll.html".equals(servletPath)
                || servletPath.startsWith("/image/") || "/login.html".equals(servletPath) || servletPath.endsWith(".css") || servletPath.endsWith(".js");

        // 如果未认证，尝试从Cookie自动登录（10天免登录）
        if(!authenticated){
            Cookie[] cookies = request.getCookies();
            String cUser = null;
            String cPwd = null;
            if(cookies != null){
                for(Cookie c : cookies){
                    if("username".equals(c.getName())) cUser = c.getValue();
                    if("password".equals(c.getName())) cPwd = c.getValue();
                }
            }
            if(cUser != null && cPwd != null){
                try{
                    if(new LoginService().check(cUser, cPwd)){
                        HttpSession newSession = request.getSession(true);
                        newSession.setAttribute("name", cUser);
                        newSession.setAttribute("pwd", cPwd);
                        authenticated = true;
                    }
                }catch (NoUserException | PasswordException ignored){
                    // 无效cookie，忽略
                }
            }
        }

        // 已认证且访问登录/首页/旧主页面时，跳转到主页面，避免重复或旧页面
        if(authenticated && ("/login.html".equals(servletPath) || "/index.html".equals(servletPath) || "/index".equals(servletPath) || "/mainbank.html".equals(servletPath))){
            response.sendRedirect(request.getContextPath()+"/mainbank.jsp");
            return;
        }

        if(authenticated || isPublic){
            filterChain.doFilter(servletRequest,servletResponse);
        }else{
            response.sendRedirect(request.getContextPath()+"/login.html");
        }
    }
}