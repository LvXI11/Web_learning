package com.lv;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/session")
public class SessionServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=utf-8");

        // ① 拿到 session（没有就自动创建一个）
        HttpSession session = req.getSession();

        System.out.println(session.isNew());
        // ② 这次请求带回来的 JSESSIONID（第一次是 null）
        System.out.println("请求带回来的 JSESSIONID = " + req.getRequestedSessionId());
        System.out.println("session.getId() = " + session.getId());

        // ③ 在 session 里累加计数（和 12/15 的 ServletContext 计数器是同一套 API）
        Integer n = (Integer) session.getAttribute("n");
        n = (n == null) ? 1 : n + 1;
        session.setAttribute("n", n);
        System.out.println("session 里的 n = " + n);
        System.out.println(session.isNew());

        resp.getWriter().write("<h1>JSESSIONID = " + session.getId() + "</h1><p>session 里的 n = " + n + "</p>");
    }
}
