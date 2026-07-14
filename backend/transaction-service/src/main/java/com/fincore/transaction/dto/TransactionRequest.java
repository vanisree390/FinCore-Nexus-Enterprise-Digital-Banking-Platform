package com.fincore.transaction.dto;

import com.fincore.transaction.entity.TransactionType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class TransactionRequest {

    @NotBlank(message = "Account Number is required")
    private String accountNumber;

    @NotNull(message = "Transaction Type is required")
    private TransactionType transactionType;

    @NotNull(message = "Amount is required")
    private BigDecimal amount;

    private String description;
}