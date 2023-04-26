package com.dynatrace.stefanhauser.demoapps.akkaforkjoin;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CustomRecursiveActionDemoServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        CustomRecursiveActionDemo d = new CustomRecursiveActionDemo();
        d.runDemo();

        resp.getWriter().write("demo completed");
    }
}
