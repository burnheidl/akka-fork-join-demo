package com.dynatrace.stefanhauser.demoapps.akkaforkjoin;

import akka.dispatch.forkjoin.ForkJoinPool;

public class Demo implements Runnable {

    public static void main(String[] args) throws InterruptedException {
        Demo d = new Demo();
        d.run();
        Thread.sleep(10_000L);
    }

    public void run(){
        CustomRecursiveAction action = new CustomRecursiveAction("abcdefghijklmnopqrstuvwxyz".repeat(10));
        ForkJoinPool commonPool = ForkJoinPool.commonPool();
        commonPool.execute(action);
        action.join();

    }
}
