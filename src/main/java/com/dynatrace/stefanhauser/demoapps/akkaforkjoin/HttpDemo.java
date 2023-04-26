package com.dynatrace.stefanhauser.demoapps.akkaforkjoin;

import io.undertow.Handlers;
import io.undertow.Undertow;
import io.undertow.Undertow.ListenerInfo;
import io.undertow.server.handlers.PathHandler;
import io.undertow.servlet.Servlets;
import io.undertow.servlet.api.DeploymentInfo;
import io.undertow.servlet.api.DeploymentManager;

import java.net.InetSocketAddress;

public class HttpDemo {

    public static void main(String[] args) {

        Undertow.Builder builder = prepareBuilder();
        Undertow server = builder
                .addHttpListener(0, "127.0.0.1")
                .build();
        server.start();
        server.getListenerInfo().stream().map(ListenerInfo::getAddress).filter(addr -> addr instanceof InetSocketAddress).findFirst().ifPresent(addr -> {
            System.out.println("started undertow.io on port " + String.valueOf(((InetSocketAddress)addr).getPort()));
        });

    }

    protected static Undertow.Builder prepareBuilder(){
        try {
            DeploymentInfo deploymentInfo = Servlets.deployment()
                    .setClassLoader(HttpDemo.class.getClassLoader())
                    .setContextPath("/")
                    .setDeploymentName("test.war")
                    .addServlets(
                            Servlets.servlet("CustomRecursiveActionDemoServlet", CustomRecursiveActionDemoServlet.class).addMapping("*.recursiveaction"),
                            Servlets.servlet("CustomRecursiveTaskDemoServlet", CustomRecursiveTaskDemoServlet.class).addMapping("*.recursivetask")
                    );
            DeploymentManager manager = Servlets.defaultContainer().addDeployment(deploymentInfo);

            manager.deploy();
            PathHandler path = Handlers.path().addPrefixPath("/", manager.start());

            return Undertow.builder().setHandler(path);
        } catch(Exception ex) {
            throw new RuntimeException(ex);
        }
    }
}
