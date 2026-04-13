package com.dev.expensetracker.controller;

import com.dev.expensetracker.model.Expense;
import com.dev.expensetracker.service.ExpenseServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@Slf4j
public class ExpenseController {

    private final ExpenseServiceImpl expenseService;

    @GetMapping("/")
    public String hello() {
        return "Server is working on port = 8080 🚀";
    }

    @GetMapping("/{id}")
    public ResponseEntity<Expense> getExpenseById(@PathVariable Long id) {
        log.info("Expense requested for id: {}", id);
        Expense response = expenseService.getExpenseById(id);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/add")
    public ResponseEntity<Expense> addExpense(@RequestBody Expense expense) {

        ResponseEntity<Expense> response = ResponseEntity.status(200).body(expense);
        expenseService.addExpense(expense);
        log.info("Added a new expense with id = {}", response.getBody().getId());

        return ResponseEntity.status(200).body(expense);
    }

    @GetMapping("/getAll")
    public List<Expense> getAllExpense() {
        List<Expense> allExp = expenseService.getAllExpenses();
        log.info("Fetched all the expense with expense size : {}", allExp.size());
        return allExp;
    }

    @DeleteMapping("/deleteById/{id}")
    public Expense deleteById(@PathVariable long id) {
        return expenseService.deleteExpenseById(id);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Expense> updateById(@RequestBody Expense newExpense) {
        Expense expense = expenseService.updateById(newExpense);
        return ResponseEntity.ok(expense);
    }
}
