package com.codeartist.expenseservice.consumer;

import com.codeartist.expenseservice.dtos.ExpenseDto;
import org.apache.kafka.common.serialization.Deserializer;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.Map;

public class ExpenseDeserializer implements Deserializer<ExpenseDto> {

    @Override
    public void close(){};
    @Override
    public void configure(Map<String, ?> configs, boolean isKey){}
    ObjectMapper objectMapper = new ObjectMapper();
    @Override
    public ExpenseDto deserialize(String args0,byte[] args1){

        ExpenseDto expenseDto = null;
        try {
            expenseDto = objectMapper.readValue(args1, ExpenseDto.class);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return expenseDto;
    }

}
