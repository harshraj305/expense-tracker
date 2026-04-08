package com.dev.expensetracker.service;

import com.dev.expensetracker.model.Category;
import com.dev.expensetracker.model.Expense;
import com.dev.expensetracker.repository.ExpenseRepository;
import com.dev.expensetracker.repository.entity.ExpenseEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository repo;

    @Override
    public void addExpense(Expense expense) {

        ExpenseEntity entity = ExpenseEntity.builder()
                .id(expense.getId())
                .amount(expense.getAmount())
                .category(expense.getCategory())
                .date(expense.getDate())
                .description(expense.getDescription())
                .name(expense.getName())
                .build();

        repo.save(entity);
    }

    @Override
    public Expense getExpenseById(Long id) {
        return repo.findById(id)
                .map(entity -> 
                        Expense.builder()
                            .id(entity.getId())
                            .name(entity.getName())
                            .description(entity.getDescription())
                            .date(entity.getDate())
                            .category(entity.getCategory())
                            .amount(entity.getAmount())
                            .build()
                ).orElse(null);
    }

    @Override
    public List<Expense> getAllExpenses() {

        return repo.findAll()
                .stream()
                .map(entity ->
                        Expense.builder()
                                .id(entity.getId())
                                .name(entity.getName())
                                .description(entity.getDescription())
                                .date(entity.getDate())
                                .category(entity.getCategory())
                                .amount(entity.getAmount())
                                .build()
                ).toList();
    }

    @Override
    public double getTotalAmount() {
        List<Expense> expenseList = getAllExpenses();
        return expenseList.stream()
                .mapToDouble(Expense::getAmount)
                .sum();
    }

    @Override
    public List<Expense> getExpenseByCategory(Category category) {
        return List.of();
    }
}
