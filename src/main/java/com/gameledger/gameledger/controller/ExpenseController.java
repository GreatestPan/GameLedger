package com.gameledger.gameledger.controller;

import com.gameledger.gameledger.entity.Expense;
import com.gameledger.gameledger.service.ExpenseService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/expense")
public class ExpenseController {
    private final ExpenseService expenseService;
    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }
    @GetMapping("/list")
    public List<Expense> getList() {
        return expenseService.getAllExpenses();
    }
}
