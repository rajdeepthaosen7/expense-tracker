package com.cams.expensetracker.controller;

import com.cams.expensetracker.dto.CreateExpenseReq;
import com.cams.expensetracker.dto.ExpenseListRes;
import com.cams.expensetracker.entity.Expense;
import com.cams.expensetracker.repository.ExpenseRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;

@RestController
@RequestMapping("/api/expenses")
@CrossOrigin(origins = "http://localhost:5173")
public class ExpenseController {
    private final ExpenseRepository repo;

    public ExpenseController(ExpenseRepository repo) { this.repo = repo; }

    @GetMapping
    public ExpenseListRes list(@RequestParam String month) {
        YearMonth ym = YearMonth.parse(month); // e.g. 2025-08
        LocalDate start = ym.atDay(1);
        LocalDate end = ym.plusMonths(1).atDay(1);
        var items = repo.findByMonth(start, end);
        var total = repo.sumByMonth(start, end);
        return new ExpenseListRes(items, total);
    }

    @GetMapping("/all")
    public ExpenseListRes listAll() {
        var items = repo.findAll();
        var total = items.stream()
                .map(Expense::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return new ExpenseListRes(items, total);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Expense create(@Valid @RequestBody CreateExpenseReq req) {
        var e = new Expense();
        e.setDate(req.date());
        e.setCategory(req.category());
        e.setDescription(req.description());
        e.setAmount(req.amount());
        return repo.save(e);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
