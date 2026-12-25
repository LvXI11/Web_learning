package com.lv.filters;

import jakarta.servlet.*;

import java.io.IOException;

public class Chain01Filter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("[C1] init");
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        System.out.println("[C1] 进入 doFilter");
        filterChain.doFilter(servletRequest, servletResponse);
        System.out.println("[C1] 离开 doFilter");
    }

    @Override
    public void destroy() {
        System.out.println("[C1] destroy");
    }
}
