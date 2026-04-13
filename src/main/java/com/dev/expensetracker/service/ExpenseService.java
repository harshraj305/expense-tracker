package com.dev.expensetracker.service;

import com.dev.expensetracker.model.Category;
import com.dev.expensetracker.model.Expense;

import java.util.List;

public interface ExpenseService {

    void addExpense(Expense expense);

    Expense getExpenseById(Long id);

    List<Expense> getAllExpenses();

    double getTotalAmount();

    List<Expense> getExpenseByCategory(Category category);

    Expense deleteExpenseById(long id);

    Expense updateById(Expense newExpense);
}
