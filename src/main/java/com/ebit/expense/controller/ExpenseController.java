package com.ebit.expense.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ebit.expense.dto.MonthlyCategorySummary;
import com.ebit.expense.entity.Expense;
import com.ebit.expense.service.ExpenseService;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {
	@Autowired
	private ExpenseService expenseService;

	@PostMapping
	public Expense addExpense(@RequestBody Expense expense) {
		return expenseService.addExpense(expense);
	}

	@PutMapping("/{id}")
	public Expense updateExpense(@PathVariable Long id, @RequestBody Expense expense) {
		return expenseService.updateExpense(id, expense);
	}

	@DeleteMapping("/{id}")
	public void deleteExpense(@PathVariable Long id) {
		expenseService.deleteExpense(id);
	}

	@GetMapping
	public List<Expense> fetchExpenses(@RequestParam(required = false) LocalDate start,
			@RequestParam(required = false) LocalDate end, @RequestParam(required = false) String category) {
		return expenseService.fetchExpenses(start, end, category);
	}

	@GetMapping("/reports/monthly-summary")
	public List<MonthlyCategorySummary> monthlySummary(@RequestParam int month, @RequestParam int year) {
		return expenseService.getMonthlySummary(month, year);
	}

	@GetMapping("/reports/top-expenses")
	public List<Expense> topExpenses(@RequestParam int month, @RequestParam int year) {
		return expenseService.getTopExpensesByMonth(month, year);
	}
}