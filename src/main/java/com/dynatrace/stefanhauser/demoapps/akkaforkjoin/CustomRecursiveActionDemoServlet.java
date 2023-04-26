package com.dynatrace.stefanhauser.demoapps.akkaforkjoin;

import akka.dispatch.forkjoin.ForkJoinPool;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.Writer;
import java.net.HttpURLConnection;
import java.net.URL;

public class CustomRecursiveActionDemoServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        Writer w = resp.getWriter();
        w.write("<html><head><title>custom recursive action demo</title></head><body>\n");
        CustomRecursiveAction action = new CustomRecursiveAction("abcdefghijklmnopqrstuvwxyz".repeat(10), str -> {
            try {
                w.write("<p>" + str + "</p>\n");
                URL url = new URL("http://www.example.com/");
                HttpURLConnection huc = (HttpURLConnection) url.openConnection();
                huc.disconnect();

            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }
        });
        ForkJoinPool commonPool = ForkJoinPool.commonPool();
        commonPool.execute(action);
        action.join();
        w.write("<p>demo completed</p>");
        w.write("</body></html>");
    }
}
