package com.dev.expensetracker.repository.entity;

import com.dev.expensetracker.model.Category;
import jakarta.persistence.*;
import lombok.*;

@Table(name="EXPENSE")
@Entity
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ExpenseEntity {

    @Id
    long id;
    String name;
    String description;
    String date;
    @Enumerated(EnumType.STRING)
    Category category;
    double amount;
}

