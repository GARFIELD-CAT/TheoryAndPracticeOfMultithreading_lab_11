package com.example.demo.controller;

import com.example.demo.service.AggregationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AggregationController {
    private final AggregationService aggregationService;

    @Autowired
    public AggregationController(AggregationService aggregationService) {
        this.aggregationService = aggregationService;
    }

    @GetMapping("api/aggregate")
    public ResponseEntity<Integer> aggregateBalances(
            @RequestParam(defaultValue = "100000") int numberOfAccounts) {

        if (numberOfAccounts <= 0) {
            return ResponseEntity.badRequest().body(0);
        }

        Integer totalBalance = aggregationService.processAndAggregate(numberOfAccounts);

        return ResponseEntity.ok(totalBalance);
    }
}
