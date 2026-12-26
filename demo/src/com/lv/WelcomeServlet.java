package com.lv;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/user/welcome")
public class WelcomeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=utf-8");
        Object loginUser = req.getSession().getAttribute("loginUser");
        System.out.println(" [welcome] session 里的 loginUser = " + loginUser);

        resp.getWriter().write(
                "<h2>欢迎你: " + loginUser + "</h2>" +
                   "<p>你的 sessionId = " + req.getSession().getId() + "</p>" +
                    "<p><a href='" + req.getContextPath() + "/logout'>退出登录</a></p>"
        );
    }
}
