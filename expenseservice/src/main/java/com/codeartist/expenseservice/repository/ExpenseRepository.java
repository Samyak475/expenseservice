package com.codeartist.expenseservice.repository;

import com.codeartist.expenseservice.entities.Expense;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.util.List;
import java.util.Optional;
@Repository
public interface ExpenseRepository extends CrudRepository<Expense,Long> {
    Optional<List<Expense>> findByUserId(String userId);
    Optional<Expense> findByUserIdAndCreatedAtBetween(String userId, Timestamp createdAt,Timestamp endTime);

    Optional<Expense> findByUserIdAndExpenseId(String userId,String expenseId);
}

