package com.fincore.transaction.service;

import com.fincore.transaction.dto.TransactionRequest;
import com.fincore.transaction.dto.TransactionResponse;

import java.util.List;
import java.util.UUID;

public interface TransactionService {

    TransactionResponse createTransaction(TransactionRequest request);

    List<TransactionResponse> getAllTransactions();

    TransactionResponse getTransactionById(UUID id);

    TransactionResponse updateTransaction(UUID id,
                                          TransactionRequest request);

    void deleteTransaction(UUID id);

    List<TransactionResponse> getTransactionsByAccount(String accountNumber);

}