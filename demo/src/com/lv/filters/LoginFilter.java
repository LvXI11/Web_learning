package com.lv.filters;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

public class LoginFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("[loginFilter] init");
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) servletRequest;
        HttpServletResponse resp = (HttpServletResponse) servletResponse;

        System.out.println("[loginFilter] 拦到: + " + req.getRequestURI());

        HttpSession session = req.getSession();
        Object loginUser = (session == null) ? null : session.getAttribute("loginUser");
        if(loginUser != null) {
            filterChain.doFilter(servletRequest, servletResponse);
        } else {
            System.out.println("【LoginFilter】未登录，踢回登录页");
            resp.sendRedirect(req.getContextPath() + "/login.html");
        }
    }

    @Override
    public void destroy() {
        System.out.println("[loginFilter] destroy");
    }
}
