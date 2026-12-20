package com.lv;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Enumeration;

public class HelloServlet extends HttpServlet {

    // 构造器，放在类里
    public HelloServlet() {
        System.out.println("【1】创建对象");
        System.out.println("构造函数里 config = " + getServletConfig());
    }

    // 覆写 init，放在 doGet 上面
    @Override
    public void init() {
        System.out.println("【2】init 初始化");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html;charset=utf-8");
        resp.getWriter().write("<h1>我的第一个 Servlet 跑通了</h1>");
        System.out.println("【3】处理了一次请求");

        System.out.println("-----ServletConfig-----");
        String school = getInitParameter("school");
        System.out.println("school = " + school);
        System.out.println("servletName = " + getServletName());
        System.out.println("config 实现类 = " + getServletConfig().getClass().getName());

        System.out.println();
        Enumeration<String> names = getInitParameterNames();
        while(names.hasMoreElements()) {
            String n = names.nextElement();
            System.out.println(getInitParameter(n));
        }
        System.out.println(getInitParameter("不存在的名字"));

        System.out.println("------ServletContext");
        ServletContext servletContext = getServletConfig().getServletContext();
        ServletContext servletContext1 = getServletContext();
        ServletContext servletContext2 = req.getServletContext();
        System.out.println("appName = " + servletContext.getInitParameter("appName"));
        System.out.println("contextPath = " + servletContext.getContextPath());
        System.out.println("realPath(/index.html) = " + servletContext.getRealPath("/index.html"));
        System.out.println("realPath(/WEB-INF/web.xml) = " + servletContext.getRealPath("/WEB-INF/web.xml"));
        //servletContext读不到servletConfig的私有参数
        System.out.println("用servletContext 读 school = " + servletContext.getInitParameter("school"));

        int count = 1;
        Object old = servletContext.getAttribute("count");
        if(old != null) {
            count = (Integer)old + 1;
        }
        servletContext.setAttribute("count", count);
        System.out.println("访问次数 = " + count);
        resp.getWriter().write("<h3>访问次数: " + count + "</h3>");

        System.out.println();
        System.out.println("realPath(index.html) = " + servletContext.getRealPath("index.html"));
        System.out.println("realPath(/) = " + servletContext.getRealPath("/"));

        System.out.println();
        System.out.println("---请求行---");
        System.out.println("method = " + req.getMethod());
        System.out.println("requestURI = " + req.getRequestURI());
        System.out.println("requestURL = " + req.getRequestURL());
        System.out.println("contextPath = " + req.getContextPath());
        System.out.println("servletPath = " + req.getServletPath());
        System.out.println("pathInfo = " + req.getPathInfo());
        System.out.println("queryString = " + req.getQueryString());
        System.out.println("protocol = " + req.getProtocol());

        System.out.println("---请求头---");
        System.out.println("User-Agent = " + req.getHeader("User-Agent"));
        System.out.println("Referer = " + req.getHeader("Referer"));
        Enumeration<String> hs = req.getHeaderNames();
        while (hs.hasMoreElements()) {
            String h = hs.nextElement();
            System.out.println(h + " : " + req.getHeader(h));
        }

        System.out.println("---------------请求转发------");
        Object msg = req.getAttribute("msg");
        System.out.println("HelloServlet 收到 request 域里的 msg = " + msg);
        resp.getWriter().write("<p>msg = " + msg + "<p>");
    }

//    @Override
//    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        this.doGet(req, resp);
//    }
}
