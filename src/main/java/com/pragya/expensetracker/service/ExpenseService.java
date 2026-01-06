package com.pragya.expensetracker.service;

import com.pragya.expensetracker.model.Expense;
import com.pragya.expensetracker.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ExpenseService {

    private final ExpenseRepository repo;

    public ExpenseService(ExpenseRepository repo) {
        this.repo = repo;
    }

    public Expense addExpense(Expense expense) {
        return repo.save(expense);
    }

    public Expense update(Long id, Expense newExpense) {
        Expense existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Expense not found"));

        existing.setTitle(newExpense.getTitle());
        existing.setCategory(newExpense.getCategory());
        existing.setAmount(newExpense.getAmount());
        existing.setDate(newExpense.getDate());

        return repo.save(existing);
    }


    public List<Expense> getAll() {
        return repo.findAll();
    }

    public List<Expense> getByCategory(String category) {
        return repo.findByCategory(category);
    }

    public List<Expense> getByDate(LocalDate from, LocalDate to) {
        return repo.findByDateBetween(from, to);
    }

    public double getTotal() {
        return repo.findAll()
                .stream()
                .mapToDouble(Expense::getAmount)
                .sum();
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
