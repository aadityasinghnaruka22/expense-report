package com.ebit.expense.dto;

public class MonthlyCategorySummary {

	private String category;
	private Double totalSpent;

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public Double getTotalSpent() {
		return totalSpent;
	}

	public void setTotalSpent(Double totalSpent) {
		this.totalSpent = totalSpent;
	}

	public MonthlyCategorySummary(String category, Double totalSpent) {
		super();
		this.category = category;
		this.totalSpent = totalSpent;
	}

	public MonthlyCategorySummary() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "MonthlyCategorySummary [category=" + category + ", totalSpent=" + totalSpent + "]";
	}

}
