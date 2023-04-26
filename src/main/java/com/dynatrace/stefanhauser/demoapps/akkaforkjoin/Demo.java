package com.dynatrace.stefanhauser.demoapps.akkaforkjoin;

import akka.dispatch.forkjoin.ForkJoinPool;

public class Demo {

    public static void main(String[] args) throws InterruptedException {
        Demo d = new Demo();
        d.runInternal();
        System.out.println("sleeping");
        Thread.sleep(10_000L);
    }

    public void runInternal(){
        CustomRecursiveAction action = new CustomRecursiveAction("abcdefghijklmnopqrstuvwxyz".repeat(10), System.out::println);
        ForkJoinPool commonPool = ForkJoinPool.commonPool();
        commonPool.execute(action);
        action.join();

    }
}
