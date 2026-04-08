package com.dev.expensetracker.repository.entity;

import com.dev.expensetracker.model.Category;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Table(name="EXPENSE")
@Entity
@Builder
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ExpenseEntity {

    @Id
    long id;
    String name;
    String description;
    String date;
    Category category;
    double amount;
}

