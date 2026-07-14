package com.fincore.transaction.controller;

import com.fincore.transaction.dto.TransactionRequest;
import com.fincore.transaction.dto.TransactionResponse;
import com.fincore.transaction.service.TransactionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin("*")
@Tag(name = "Transaction Service", description = "CRUD APIs for Banking Transactions")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @Operation(summary = "Create Transaction")
    @PostMapping
    public ResponseEntity<TransactionResponse> createTransaction(
            @Valid @RequestBody TransactionRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.createTransaction(request));
    }

    @Operation(summary = "Get All Transactions")
    @GetMapping
    public ResponseEntity<List<TransactionResponse>> getAllTransactions() {

        return ResponseEntity.ok(service.getAllTransactions());
    }

    @Operation(summary = "Get Transaction By ID")
    @GetMapping("/{id}")
    public ResponseEntity<TransactionResponse> getTransactionById(
            @PathVariable UUID id) {

        return ResponseEntity.ok(service.getTransactionById(id));
    }

    @Operation(summary = "Update Transaction")
    @PutMapping("/{id}")
    public ResponseEntity<TransactionResponse> updateTransaction(
            @PathVariable UUID id,
            @Valid @RequestBody TransactionRequest request) {

        return ResponseEntity.ok(service.updateTransaction(id, request));
    }

    @Operation(summary = "Delete Transaction")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTransaction(
            @PathVariable UUID id) {

        service.deleteTransaction(id);

        return ResponseEntity.ok("Transaction Deleted Successfully");
    }

    @Operation(summary = "Get Account Statement")
    @GetMapping("/account/{accountNumber}")
    public ResponseEntity<List<TransactionResponse>> getStatement(
            @PathVariable String accountNumber) {

        return ResponseEntity.ok(service.getTransactionsByAccount(accountNumber));
    }
}