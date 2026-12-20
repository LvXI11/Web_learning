package com.lv;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/redir")
public class RedirectServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("【R】RedirectServlet 收到请求，准备重定向");

        // 同样往 request 域放数据，看它能不能带过去
        req.setAttribute("msg", "我是重定向前放进去的数据");

        // 重定向：必须带 contextPath（浏览器解析，/ = 服务器根）
        resp.sendRedirect(req.getContextPath() + "/hello");
    }
}
