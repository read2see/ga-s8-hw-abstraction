package com.ga.abstraction.exercise_1;

public class FinanceDepartment extends Department implements BudgetManager {

    private double yearlyBudget;

    public FinanceDepartment(String name, int staffCount, double yearlyBudget) {
        super(name, staffCount);
        this.yearlyBudget = yearlyBudget;
    }

    @Override
    public double calculateAnnualBudget() {
        return yearlyBudget;
    }

    @Override
    public void approveExpense(double amount) {
        if (amount <= yearlyBudget) {
            System.out.println("Expense of $" + amount + " approved.");
            yearlyBudget -= amount;
        } else {
            System.out.println("Expense denied. Not enough budget.");
        }
    }

    @Override
    public String toString() {
        return "FinanceDepartment{" +
                "yearlyBudget=" + yearlyBudget +
                '}';
    }
}
