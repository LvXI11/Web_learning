package com.lv;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/cookie")
public class CookieServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=utf-8");

        // ① 浏览器这次带回来了哪些 Cookie（第一次访问时是 null）
        System.out.println("------本次请求带回的 Cookie ------");
        Cookie[] cookies = req.getCookies();
        if(cookies == null) {
            System.out.println("浏览器什么都没带（第一次访问）");
        } else {
            for(Cookie c : cookies) {
                System.out.println(c.getName() + " = " + c.getValue());
            }
        }

        // ② 服务器下发一个 Cookie
        Cookie cookie = new Cookie("user", "lv");
        cookie.setMaxAge(60 * 5);
        resp.addCookie(cookie);
        System.out.println("----- 已下发 Cookie：user=lv -----");

        resp.getWriter().write("<h1>Cookie 测试</h1><p>已下发 user=lv，再刷新一次看控制台</p>");
    }
}
