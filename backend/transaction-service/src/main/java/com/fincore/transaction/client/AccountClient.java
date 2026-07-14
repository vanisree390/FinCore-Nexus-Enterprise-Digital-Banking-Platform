package com.fincore.transaction.client;

import com.fincore.transaction.dto.Account;
import com.fincore.transaction.dto.BalanceUpdateRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(
        name = "accountmicroservice",
        url = "http://localhost:8080"
)
public interface AccountClient {

    @PutMapping("/api/accounts/updateBalance/{accountNumber}")
    Account updateBalance(
            @PathVariable("accountNumber") String accountNumber,
            @RequestBody BalanceUpdateRequest request
    );
}