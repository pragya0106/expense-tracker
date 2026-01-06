package com.pragya.expensetracker.controller;

import com.pragya.expensetracker.model.Expense;
import com.pragya.expensetracker.service.ExpenseService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {

    private final ExpenseService service;

    public ExpenseController(ExpenseService service) {
        this.service = service;
    }

    @PostMapping
    public Expense add(@RequestBody Expense expense) {
        return service.addExpense(expense);
    }

    @PutMapping("/{id}")
    public Expense update(@PathVariable Long id,
                          @RequestBody Expense expense) {
        return service.update(id, expense);
    }


    @GetMapping
    public List<Expense> getAll() {
        return service.getAll();
    }

    @GetMapping("/total")
    public double total() {
        return service.getTotal();
    }

    @GetMapping("/filter")
    public List<Expense> filter(@RequestParam String category) {
        return service.getByCategory(category);
    }

    @GetMapping("/date")
    public List<Expense> byDate(@RequestParam LocalDate from,
                                @RequestParam LocalDate to) {
        return service.getByDate(from, to);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
