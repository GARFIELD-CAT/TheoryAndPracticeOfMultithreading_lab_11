package com.example.demo.service;

import com.example.demo.model.AccountBalance;
import com.example.demo.task.AggregationTask;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ForkJoinPool;


@Service
public class AggregationService {

    private final ForkJoinPool forkJoinPool = new ForkJoinPool();

    public List<AccountBalance> generateAccountBalances(int count) {
        List<AccountBalance> balances = new ArrayList<>(count);
        Random random = new Random();
        for (int i = 0; i < count; i++) {
            Integer balance = random.nextInt(10000) + 10000;
            balances.add(new AccountBalance("ACC-" + i, balance));
        }
        return balances;
    }

    public Integer aggregateBalances(List<AccountBalance> balances) {
        if (balances == null || balances.isEmpty()) {
            return 0;
        }

        AggregationTask task = new AggregationTask(balances, 0, balances.size());

        return forkJoinPool.invoke(task);
    }

    public Integer processAndAggregate(int numberOfAccounts) {
        List<AccountBalance> accountBalances = generateAccountBalances(numberOfAccounts);
        System.out.println("Generated " + accountBalances.size() + " account balances.");
        accountBalances.stream().limit(5).forEach(System.out::println);

        long startTime = System.currentTimeMillis();
        Integer totalBalance = aggregateBalances(accountBalances);
        long endTime = System.currentTimeMillis();

        System.out.println("Aggregation completed in: " + (endTime - startTime) + " ms");
        return totalBalance;
    }

    @PreDestroy
    public void shutdown() {
        forkJoinPool.shutdown();
        System.out.println("ForkJoinPool shutdown.");
    }

}