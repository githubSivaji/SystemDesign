package service;

import entity.Expense;
import entity.Group;
import entity.User;
import enums.SplitType;

import java.math.BigDecimal;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ExpenseService {
    private Map<String, Expense> expenses = new ConcurrentHashMap<>();

    public Expense createExpense(String expenseId, String description, BigDecimal amount,
                                 SplitType splitType, User createdBy, User paidBy,
                                 Group group) {

        Expense expense=new Expense(expenseId, description, amount,
                splitType, createdBy, paidBy, group);
      expenses.put(expenseId, expense);
        return expense;


    }
    public Expense getExpenseById(String expenseId) {
        Expense expense = expenses.get(expenseId);

        if (expense == null) {
            throw new IllegalArgumentException("Expense not found");
        }

        return expense;
    }

}
