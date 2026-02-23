package com.codeartist.expenseservice.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.*;
import com.fasterxml.jackson.databind.ObjectMapper;


import java.sql.Timestamp;

@Builder
@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
@AllArgsConstructor
@NoArgsConstructor
public class ExpenseDto {
    @JsonProperty(namespace = "user_id")
    private String userId;
    @JsonProperty(namespace = "expense_id")
    private String expenseId;
    @JsonProperty(namespace = "currency")
    private String currency;
    @JsonProperty(namespace = "amount")
    @NonNull
    private String amount;
    @JsonProperty(namespace = "merchant")
    private String merchant;
    @JsonProperty(namespace = "created_at")
    private Timestamp createdAt;

    @JsonProperty(namespace = "updated_at")
    private Timestamp updatedAt;

    public  ExpenseDto(String json){
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            ExpenseDto expenseDto = objectMapper.readValue(json, ExpenseDto.class);
            this.expenseId = expenseDto.getExpenseId();
            this.userId = expenseDto.getUserId();
            this.amount = expenseDto.getAmount();
            this.merchant = expenseDto.getMerchant();
            this.currency = expenseDto.getCurrency();
            this.createdAt = expenseDto.getCreatedAt();
            this.updatedAt = expenseDto.getUpdatedAt();
        }catch (Exception e){
            throw  new RuntimeException("unable to parse the value using deserialiser"+e);
        }
    }
}

