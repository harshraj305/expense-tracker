package com.dev.expensetracker.controller;

import com.dev.expensetracker.model.Expense;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
public class ExpenseController {

    @GetMapping("/")
    public String hello() {
        return "Server is working on port = 8080 🚀";
    }

    @PostMapping("/add")
    public ResponseEntity<Expense> addExpense(@RequestBody Expense expense) {

        System.out.println(expense);
        ResponseEntity<Expense> response = ResponseEntity.status(200).body(expense);
        log.info("Added a new expense with id = {}", response.getBody().getId());

        return ResponseEntity.status(200).body(response.getBody());
    }
}
