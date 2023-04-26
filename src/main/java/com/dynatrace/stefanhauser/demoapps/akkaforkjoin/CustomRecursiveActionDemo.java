package com.dynatrace.stefanhauser.demoapps.akkaforkjoin;

import akka.dispatch.forkjoin.ForkJoinPool;

public class CustomRecursiveActionDemo {

    public void runDemo(){
        CustomRecursiveAction action = new CustomRecursiveAction("abcdefghijklmnopqrstuvwxyz".repeat(10));
        ForkJoinPool commonPool = ForkJoinPool.commonPool();
        commonPool.execute(action);
        action.join();
    }
}
