package com.example.demo.task;

import com.example.demo.model.AccountBalance;

import java.util.List;
import java.util.concurrent.RecursiveTask;

public class AggregationTask extends RecursiveTask<Integer> {

    private static final int THRESHOLD = 1000;
    private final List<AccountBalance> balances;
    private final int start;
    private final int end;

    public AggregationTask(List<AccountBalance> balances, int start, int end) {
        this.balances = balances;
        this.start = start;
        this.end = end;
    }

    @Override
    protected Integer compute() {
        int length = end - start;

        if (length <= THRESHOLD) {
            return computeDirectly();
        } else {
            int mid = (start + end) / 2;

            AggregationTask leftTask = new AggregationTask(balances, start, mid);
            AggregationTask rightTask = new AggregationTask(balances, mid, end);

            leftTask.fork();
            Integer rightResult = rightTask.compute();

            Integer leftResult = leftTask.join();
            return leftResult + rightResult;
        }
    }

    private Integer computeDirectly() {
        int sum = 0;

        for (int i = start; i < end; i++) {
            sum = sum + balances.get(i).getBalance();
        }

        return sum;
    }
}