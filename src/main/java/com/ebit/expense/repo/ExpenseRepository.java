package com.ebit.expense.repo;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

import com.ebit.expense.dto.MonthlyCategorySummary;
import com.ebit.expense.entity.Expense;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
	List<Expense> findByCategory(String category);

	List<Expense> findByDateBetween(LocalDate start, LocalDate end);

	@Query("SELECT new com.ebit.expense.dto.MonthlyCategorySummary(e.category, SUM(e.amount)) " +
		       "FROM Expense e WHERE MONTH(e.date) = :month AND YEAR(e.date) = :year GROUP BY e.category")
		List<MonthlyCategorySummary> getMonthlySummary(@Param("month") int month, @Param("year") int year);


	@Query("SELECT e FROM Expense e WHERE MONTH(e.date) = :month AND YEAR(e.date) = :year ORDER BY e.amount DESC")
	Page<Expense> getTopExpensesByMonth(@Param("month") int month, @Param("year") int year, Pageable pageable);

}
