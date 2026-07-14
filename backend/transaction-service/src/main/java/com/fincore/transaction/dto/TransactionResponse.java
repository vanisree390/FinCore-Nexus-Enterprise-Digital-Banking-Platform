package com.fincore.transaction.dto;

import com.fincore.transaction.entity.TransactionType;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class TransactionResponse {

    private UUID id;

    private String accountNumber;

    private TransactionType transactionType;

    private BigDecimal amount;

    private String description;

    private LocalDateTime transactionDate;
}