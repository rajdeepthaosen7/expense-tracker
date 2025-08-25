package com.cams.expensetracker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CreateExpenseReq(
        @NotNull LocalDate date,
        @NotBlank String category,
        @NotBlank String description,
        @NotNull @Positive BigDecimal amount
        ) {}

