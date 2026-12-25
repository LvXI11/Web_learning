package com.lv.filters;

import jakarta.servlet.*;

import java.io.IOException;

public class Chain02Filter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("[C2] init");
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        System.out.println("[C2] 进入 doFilter");
        filterChain.doFilter(servletRequest, servletResponse);
        System.out.println("[C2] 离开 doFilter");
    }

    @Override
    public void destroy() {
        System.out.println("[C2] destroy");
    }
}
