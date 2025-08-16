package com.bank.web;

import javax.servlet.ServletContext;
import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSessionAttributeListener;
import javax.servlet.http.HttpSessionBindingEvent;

@WebListener
public class AuthUserAttributeListener implements HttpSessionAttributeListener {
    private static final String ATTR_CTX = "onlineCount";

    @Override
    public void attributeAdded(HttpSessionBindingEvent event) {
        if ("user".equals(event.getName())) {
            ServletContext ctx = event.getSession().getServletContext();
            synchronized (ctx) {
                Integer count = (Integer) ctx.getAttribute(ATTR_CTX);
                if (count == null) count = 0;
                ctx.setAttribute(ATTR_CTX, count + 1);
            }
        }
    }

    @Override
    public void attributeRemoved(HttpSessionBindingEvent event) {
        if ("user".equals(event.getName())) {
            ServletContext ctx = event.getSession().getServletContext();
            synchronized (ctx) {
                Integer count = (Integer) ctx.getAttribute(ATTR_CTX);
                if (count == null || count <= 0) {
                    ctx.setAttribute(ATTR_CTX, 0);
                } else {
                    ctx.setAttribute(ATTR_CTX, count - 1);
                }
            }
        }
    }

    @Override
    public void attributeReplaced(HttpSessionBindingEvent event) {
        // treat replace as remove then add
        attributeRemoved(event);
        attributeAdded(event);
    }
}
