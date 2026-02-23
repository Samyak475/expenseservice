package com.codeartist.expenseservice.consumer;

import com.codeartist.expenseservice.services.ExpenseServices;
import com.codeartist.expenseservice.dtos.ExpenseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ExpenseConsumer {

    public ExpenseServices expenseService;

    @Autowired
    ExpenseConsumer(ExpenseServices expenseService){
        this.expenseService = expenseService;
        System.out.println("here to listen");
    }

    @KafkaListener(topics = "${spring.kafka.topic-json.name}",groupId = "${spring.kafka.consumer.group-id}")
    public void listen(ExpenseDto expenseDto){
        expenseService.createExpense(expenseDto);
    }
}
