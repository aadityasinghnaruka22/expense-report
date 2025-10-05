package com.ebit.expense.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.ebit.expense.dto.MonthlyCategorySummary;
import com.ebit.expense.entity.Expense;
import com.ebit.expense.repo.ExpenseRepository;

@Service
public class ExpenseService {
	@Autowired
	private ExpenseRepository expenseRepository;

	public Expense addExpense(Expense expense) {
		return expenseRepository.save(expense);
	}

	public Expense updateExpense(Long id, Expense expense) {
		Expense existing = expenseRepository.findById(id).orElseThrow();
		existing.setAmount(expense.getAmount());
		existing.setCategory(expense.getCategory());
		existing.setDate(expense.getDate());
		existing.setDescription(expense.getDescription());
		return expenseRepository.save(existing);
	}

	public void deleteExpense(Long id) {
		expenseRepository.deleteById(id);
	}

	public List<Expense> fetchExpenses(LocalDate start, LocalDate end, String category) {
		if (start != null && end != null) {
			return expenseRepository.findByDateBetween(start, end);
		} else if (category != null) {
			return expenseRepository.findByCategory(category);
		} else {
			return expenseRepository.findAll();
		}
	}
	
	public List<MonthlyCategorySummary> getMonthlySummary(int month, int year) {
        return expenseRepository.getMonthlySummary(month, year);
    }

    public List<Expense> getTopExpensesByMonth(int month, int year) {
        Pageable topFive = PageRequest.of(0, 5);
        return expenseRepository.getTopExpensesByMonth(month, year, topFive).getContent();
    }
}
