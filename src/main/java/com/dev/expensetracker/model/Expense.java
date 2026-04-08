package com.dev.expensetracker.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class Expense {
    long id;
    String name;
    String description;
    String date;
    Category category;
    double amount;
}
