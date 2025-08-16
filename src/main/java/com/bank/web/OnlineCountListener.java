package com.bank.web;

import javax.servlet.ServletContext;
import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

@WebListener
public class OnlineCountListener implements HttpSessionListener {

    private static final String ATTR = "onlineCount";

    @Override
    public void sessionCreated(HttpSessionEvent se) {
        ServletContext ctx = se.getSession().getServletContext();
        synchronized (ctx) {
            if (ctx.getAttribute(ATTR) == null) {
                ctx.setAttribute(ATTR, 0);
            }
        }
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent se) {
        // Do not change authenticated user count here.
    }
}
