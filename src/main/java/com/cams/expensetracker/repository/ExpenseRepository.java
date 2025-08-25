package com.cams.expensetracker.repository;

import com.cams.expensetracker.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    @Query("select e from Expense e where e.date >= :start and e.date < :end order by e.date desc, e.id desc")
    List<Expense> findByMonth(@Param("start")LocalDate start, @Param("end") LocalDate end);

    @Query("select coalesce(sum(e.amount), 0) from Expense e where e.date >= :start and e.date < :end")
    BigDecimal sumByMonth(@Param("start")LocalDate start, @Param("end")LocalDate end);

}
