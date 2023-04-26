package com.dynatrace.stefanhauser.demoapps.akkaforkjoin;

import akka.dispatch.forkjoin.ForkJoinPool;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class CustomRecursiveTaskDemoServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int[] ra = new int[200];
        for(int i = 0; i < 200; i++){
            ra[i] = i;
        }

        resp.getWriter().write("<html><head><title>custom recursive task demo</title></head><body>\n");
        CustomRecursiveTask task = new CustomRecursiveTask(ra, callback -> {
           try {
               resp.getWriter().write("<p>" + callback + "</p>\n");
               HttpClientRequestAction.runHTTPRequest();
           } catch (Exception e){
               throw new RuntimeException(e);
           }
        });

        ForkJoinPool pool = ForkJoinPool.commonPool();
        pool.execute(task);
        int result = task.join();
        resp.getWriter().write("<h3>Result: " + result + "</h3>\n");
        resp.getWriter().write("</body></html>");

    }
}
