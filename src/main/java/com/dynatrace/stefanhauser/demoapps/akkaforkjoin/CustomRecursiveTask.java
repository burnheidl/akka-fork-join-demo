package com.dynatrace.stefanhauser.demoapps.akkaforkjoin;

import akka.dispatch.forkjoin.ForkJoinTask;
import akka.dispatch.forkjoin.RecursiveTask;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.function.Consumer;

public class CustomRecursiveTask extends RecursiveTask<Integer> {
    private int[] arr;

    private static final int THRESHOLD = 20;

    private final Consumer<String> callback;

    public CustomRecursiveTask(int[] arr, Consumer<String> callback) {
        this.arr = arr;
        this.callback = callback;
    }

    @Override
    protected Integer compute() {
        if (arr.length > THRESHOLD) {
            return ForkJoinTask.invokeAll(createSubtasks())
                    .stream()
                    .mapToInt(ForkJoinTask::join)
                    .sum();
        } else {
            return processing(arr);
        }
    }

    private Collection<CustomRecursiveTask> createSubtasks() {
        List<CustomRecursiveTask> dividedTasks = new ArrayList<>();
        dividedTasks.add(new CustomRecursiveTask(
                Arrays.copyOfRange(arr, 0, arr.length / 2), callback));
        dividedTasks.add(new CustomRecursiveTask(
                Arrays.copyOfRange(arr, arr.length / 2, arr.length), callback));
        return dividedTasks;
    }

    public Integer processing(int[] arr) {
        final String threadName = Thread.currentThread().getName();
        String msg = threadName + ": processing [" + join(arr) + "].";
        callback.accept(msg);
        System.out.println(msg);
        return Arrays.stream(arr)
                .filter(a -> a > 10 && a < 27)
                .map(a -> a * 10)
                .sum();
    }

    private static String join(int[] arr) {
        StringBuilder b = new StringBuilder();
        for (int i : arr) {
            b.append(i).append(',');
        }
        b.setLength(b.length() - 1);
        return b.toString();
    }
}