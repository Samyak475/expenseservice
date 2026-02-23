package com.codeartist.expenseservice.controller;

import com.codeartist.expenseservice.dtos.ExpenseDto;
import com.codeartist.expenseservice.services.ExpenseServices;
import jakarta.websocket.server.PathParam;
import lombok.Getter;
import lombok.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ExpenseController {

    private final ExpenseServices expenseServices;
    @Autowired
    ExpenseController(ExpenseServices expenseServices){
        this.expenseServices = expenseServices;
    }

    @GetMapping("/expense/v1/getExpense")
    public ResponseEntity<List<ExpenseDto>> getExpenses(@PathParam("user_id")@NonNull String userID){

        try {
            List<ExpenseDto> expenseDtoList = expenseServices.getExpenses(userID);
            return new ResponseEntity<>(expenseDtoList,HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
