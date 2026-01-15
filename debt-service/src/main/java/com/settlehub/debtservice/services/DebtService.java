package com.settlehub.debtservice.services;

import com.settlehub.core.DTOs.TransactionRequestDTO;

public interface DebtService {
    Boolean createDebtEntries(TransactionRequestDTO transactionEventDTO);
}
