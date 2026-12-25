package com.lv.filters;

import jakarta.servlet.*;

import java.io.IOException;

public class Target01Filter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("TargetFilter init 初始化");
    }

    @Override
    public void destroy() {
        System.out.println("TargetFilter destroy 销毁");
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        System.out.println("过滤器执行: Target01Filter");
        String message = servletRequest.getParameter("message");

        if("monster".equals(message)) {
            filterChain.doFilter(servletRequest, servletResponse);
        } else {
            servletRequest.getRequestDispatcher("/special").forward(servletRequest, servletResponse);
        }
    }
}
