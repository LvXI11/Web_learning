package com.lv;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/scope")
public class ScopeServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=utf-8");

        // ① request 域
        Integer reqN = (Integer) req.getAttribute("n");
        reqN = (reqN == null) ? 1 : reqN + 1;
        req.setAttribute("n", reqN);

        // ② session 域
        HttpSession session = req.getSession();
        Integer sesN = (Integer) session.getAttribute("n");
        sesN = (sesN == null) ? 1 : sesN + 1;
        session.setAttribute("n", sesN);

        // ③ application 域（ServletContext）
        ServletContext application = getServletContext();
        Integer appN = (Integer) application.getAttribute("n");
        appN = (appN == null) ? 1 : appN + 1;
        application.setAttribute("n", appN);

        resp.getWriter().write(
                "<h3>三个域各存一个n</3>" +
                  "<p>request n = " + reqN + "</p>" +
                  "<p>session n = " + sesN + "  (JSESSIONID=" + session.getId() + ")</p>" +
                  "<p>application n = " + appN + "</p>");
    }
}
