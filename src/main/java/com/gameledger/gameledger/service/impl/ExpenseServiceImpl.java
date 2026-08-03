package com.gameledger.gameledger.service.impl;

import com.gameledger.gameledger.entity.Expense;
import com.gameledger.gameledger.mapper.ExpenseMapper;
import com.gameledger.gameledger.service.ExpenseService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseServiceImpl implements ExpenseService {
    private final ExpenseMapper expenseMapper;
    public ExpenseServiceImpl(ExpenseMapper expenseMapper) {
        this.expenseMapper = expenseMapper;
    }
    @Override
    public List<Expense> getAllExpenses() {
        return expenseMapper.selectList(null);
    }
}
