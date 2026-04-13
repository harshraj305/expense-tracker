package com.dev.expensetracker.service;

import com.dev.expensetracker.model.Category;
import com.dev.expensetracker.model.Expense;
import com.dev.expensetracker.repository.ExpenseRepository;
import com.dev.expensetracker.repository.entity.ExpenseEntity;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository repo;
    private final ModelMapper modelMapper;

    @Override
    public void addExpense(Expense expense) {

        ExpenseEntity entity = modelMapper.map(expense, ExpenseEntity.class);
        repo.save(entity);
    }

    @Override
    public Expense getExpenseById(Long id) {

        Optional<ExpenseEntity> expense = repo.findById(id);
        return modelMapper.map(expense, Expense.class);
    }

    @Override
    public List<Expense> getAllExpenses() {

        return repo.findAll()
                .stream()
                .map(e ->
                    modelMapper.map(e, Expense.class)
                )
                .toList();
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

    @Override
    public Expense deleteExpenseById(long id) {

        Optional<ExpenseEntity> expense = repo.findById(id);

        if (expense.isPresent()) {
            repo.deleteById(id);
        }
        return modelMapper.map(expense, Expense.class);
    }

    @Override
    public Expense updateById(Expense newExpense) {
        
        ExpenseEntity entity = repo.findById(newExpense.getId())
                .orElseThrow(() -> new RuntimeException("Expense not found"));

        entity.setAmount(newExpense.getAmount());
        entity.setDate(newExpense.getDate());
        entity.setCategory(newExpense.getCategory());
        entity.setName(newExpense.getName());
        entity.setDescription(newExpense.getDescription());

        repo.save(entity);

        return modelMapper.map(entity, Expense.class);
    }
}
