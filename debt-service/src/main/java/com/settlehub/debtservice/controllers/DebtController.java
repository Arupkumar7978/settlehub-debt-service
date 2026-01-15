package com.settlehub.debtservice.controllers;


import com.settlehub.core.DTOs.ResponseDTO;
import com.settlehub.core.DTOs.TransactionRequestDTO;
import com.settlehub.debtservice.services.DebtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;

@RestController
public class DebtController {

    @Autowired
    private DebtService debtService;

    @PostMapping("/create")
    public ResponseEntity<ResponseDTO<String>> createDebtEntries(@RequestBody TransactionRequestDTO transactionEventDTO){
        Boolean isCreated = debtService.createDebtEntries(transactionEventDTO);
        String message = isCreated ? "Debt entries created" : "Failed to create debt entries.";
        ResponseDTO<String> responseDTO = new ResponseDTO<>(isCreated, message, null);
        return ResponseEntity.ok(responseDTO);
    };
}
