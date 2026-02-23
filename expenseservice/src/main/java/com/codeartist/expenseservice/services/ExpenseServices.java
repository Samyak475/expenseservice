package com.codeartist.expenseservice.services;

import com.codeartist.expenseservice.dtos.ExpenseDto;
import com.codeartist.expenseservice.entities.Expense;
import com.codeartist.expenseservice.repository.ExpenseRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;

@Service
public class ExpenseServices {
    private final ExpenseRepository expenseRepository;
    private final ObjectMapper objectMapper = new ObjectMapper();
    @Autowired
    ExpenseServices(ExpenseRepository expenseRepository){
        this.expenseRepository = expenseRepository;
    }

    public ExpenseDto createExpense(ExpenseDto expenseDto){
        Expense expense = objectMapper.convertValue(expenseDto, Expense.class);
        try{
           ExpenseDto expenseDto1 = objectMapper.convertValue(expenseRepository.save(expense), ExpenseDto.class);
           return expenseDto1;
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }
    public List<ExpenseDto> getExpenses(String userId){
        Optional<List<Expense>> usersAllExpenses = expenseRepository.findByUserId(userId);
        if(usersAllExpenses.isEmpty())return null;
       return objectMapper.convertValue(usersAllExpenses.get(), new TypeReference<List<ExpenseDto>>(){});

    }
    public  Boolean updateExpense(ExpenseDto expenseDto){

        Optional<Expense> currentExpense = expenseRepository.findByUserIdAndExpenseId(expenseDto.getUserId(), expenseDto.getExpenseId());
        if(currentExpense.isEmpty()) return false;

        Expense  expense = currentExpense.get();
        expense.setAmount(expenseDto.getAmount());
        expense.setCurrency(expenseDto.getCurrency());
        expense.setMerchant(expenseDto.getMerchant());
        expenseRepository.save(expense);
        return true;
    }
}
