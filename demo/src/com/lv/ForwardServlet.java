package com.lv;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/fwd")
public class ForwardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("【F】ForwardServlet 收到请求，准备转发");

        // 往 request 域里放数据 —— 转发时同一个 request 会跟着过去
        req.setAttribute("msg", "我是转发前放进去的数据");

        // 转发：不带 /demo（服务器解析，/ = 应用根）
        req.getRequestDispatcher("/hello").forward(req, resp);

        System.out.println("【F】forward 后面这行 —— 你说它还会打印吗？");//应该会
    }
}
