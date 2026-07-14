package com.fincore.transaction.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Account {

    private Long accountId;
    private String accountNumber;
    private String accountHolderName;
    private String accountType;
    private Double balance;
    private String status;
}