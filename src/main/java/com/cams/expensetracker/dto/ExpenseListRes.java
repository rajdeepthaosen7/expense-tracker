package com.cams.expensetracker.dto;

import com.cams.expensetracker.entity.Expense;

import java.math.BigDecimal;
import java.util.List;

public record ExpenseListRes(
        List<Expense> items,
        BigDecimal total
){}
