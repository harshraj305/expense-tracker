package com.dev.expensetracker.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Expense {
    long id;
    String name;
    String description;
    String date;
    Enum<Category> category;
    double amount;
}
