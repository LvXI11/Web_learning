package com.lv;

import com.sun.net.httpserver.HttpsServer;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Map;

@WebServlet("/param")
public class ParamServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=utf-8");
        System.out.println("method = " + req.getMethod());

        //1.一次拿全部
        System.out.println("----一次性全部拿----");
        Map<String, String[]> map = req.getParameterMap();
        for(String key : map.keySet()) {
            System.out.println(key + " = " + Arrays.toString(map.get(key)));
        }
        System.out.println("---------------------");

        //2.按名字拿一个
        System.out.println("----按名字拿一个----");
        System.out.println("nick = " + req.getParameter("nick"));
        System.out.println("season = " + req.getParameter("season"));
        System.out.println("team(只取第一个)  = " + req.getParameter("team"));
        System.out.println("不存在的参数  = " + req.getParameter("没这个 "));
        System.out.println();

        //3.多值用 getParameterValues
        System.out.println("---多值用 getParameterValues---");
        String[] teams = req.getParameterValues("team");
        System.out.println("teams = " + Arrays.toString(teams));
        System.out.println();

        //4。回显到页面
        System.out.println("---回显到页面---");
        PrintWriter out = resp.getWriter();
        out.write("<h3>参数回显</h3>");
        out.write("<p>昵称: " + req.getParameter("nick") + "<p>");
        out.write("<p>季节: " + req.getParameter("season") + "<p>");
        out.write("<p>球队：" + Arrays.toString(teams) + "</p>");
        out.write("<p>运动：" + req.getParameter("sport") + "</p>");
        out.write("<p>自我介绍：" + req.getParameter("desc") + "</p>");
        out.write("<p>userId(隐藏域)：" + req.getParameter("userId") + "</p>");

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}
