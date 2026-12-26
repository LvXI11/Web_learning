package com.lv;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // ① 取表单参数
        req.setCharacterEncoding("utf-8");
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        System.out.println("【登录】收到：" + username + " / " + password);
        // ② 校验
        if("lv".equals(username) && "123456".equals(password)) {
            HttpSession session = req.getSession();
            session.setAttribute("loginUser", username);

            resp.sendRedirect(req.getContextPath() + "/user/welcome");
        } else {
            resp.setContentType("text/html;charset=utf-8");
            resp.getWriter().write("<h2>账号或密码错误, <a href='login.html'>返回登录</a></h2>");
        }
    }
}
