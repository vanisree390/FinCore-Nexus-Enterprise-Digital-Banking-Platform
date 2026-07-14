package com.fincore.transaction.service;
import com.fincore.transaction.dto.Account;
import com.fincore.transaction.client.AccountClient;
import com.fincore.transaction.dto.BalanceUpdateRequest;
import com.fincore.transaction.dto.TransactionRequest;
import com.fincore.transaction.dto.TransactionResponse;
import com.fincore.transaction.entity.Transaction;
import com.fincore.transaction.exception.ResourceNotFoundException;
import com.fincore.transaction.repository.TransactionRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class TransactionServiceImpl implements TransactionService {

    private static final Logger logger =
            LoggerFactory.getLogger(TransactionServiceImpl.class);

    private final TransactionRepository repository;
    private final AccountClient accountClient;

    public TransactionServiceImpl(TransactionRepository repository,
                                  AccountClient accountClient) {
        this.repository = repository;
        this.accountClient = accountClient;
    }
    @Override
    public TransactionResponse createTransaction(TransactionRequest request) {

        Transaction transaction = Transaction.builder()
                .accountNumber(request.getAccountNumber())
                .transactionType(request.getTransactionType())
                .amount(request.getAmount())
                .description(request.getDescription())
                .build();

        Transaction savedTransaction = repository.save(transaction);

        BalanceUpdateRequest balanceRequest =
                new BalanceUpdateRequest(
                        request.getAmount().doubleValue(),
                        request.getTransactionType().name()
                );

        Account account = accountClient.updateBalance(
                request.getAccountNumber(),
                balanceRequest
        );

        System.out.println(account);

        logger.info(
                "Transaction Created Successfully | ID={} | Account={} | Type={} | Amount={}",
                savedTransaction.getId(),
                savedTransaction.getAccountNumber(),
                savedTransaction.getTransactionType(),
                savedTransaction.getAmount()
        );

        return mapToResponse(savedTransaction);
    }
    @Override
    public List<TransactionResponse> getAllTransactions() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public TransactionResponse getTransactionById(UUID id) {

        Transaction transaction = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Transaction not found"));

        return mapToResponse(transaction);
    }

    @Override
    public TransactionResponse updateTransaction(UUID id,
                                                 TransactionRequest request) {

        Transaction transaction = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Transaction not found"));

        transaction.setAccountNumber(request.getAccountNumber());
        transaction.setTransactionType(request.getTransactionType());
        transaction.setAmount(request.getAmount());
        transaction.setDescription(request.getDescription());

        return mapToResponse(repository.save(transaction));
    }

    @Override
    public void deleteTransaction(UUID id) {

        Transaction transaction = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Transaction not found"));

        repository.delete(transaction);
    }

    @Override
    public List<TransactionResponse> getTransactionsByAccount(String accountNumber) {

        return repository.findByAccountNumber(accountNumber)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private TransactionResponse mapToResponse(Transaction transaction) {

        return TransactionResponse.builder()
                .id(transaction.getId())
                .accountNumber(transaction.getAccountNumber())
                .transactionType(transaction.getTransactionType())
                .amount(transaction.getAmount())
                .description(transaction.getDescription())
                .transactionDate(transaction.getTransactionDate())
                .build();
    }
}