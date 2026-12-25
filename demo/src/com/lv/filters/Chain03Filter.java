package com.lv.filters;

import jakarta.servlet.*;

import java.io.IOException;

public class Chain03Filter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("[C3] init");
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        System.out.println("[C3] 进入 doFilter");
        filterChain.doFilter(servletRequest, servletResponse);
        System.out.println("[C3] 离开 doFilter");
    }

    @Override
    public void destroy() {
        System.out.println("[C3] destroy");
    }
}
