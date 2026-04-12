package com.dev.expensetracker.model;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Expense {
    long id;
    String name;
    String description;
    String date;
    Category category;
    double amount;
}
