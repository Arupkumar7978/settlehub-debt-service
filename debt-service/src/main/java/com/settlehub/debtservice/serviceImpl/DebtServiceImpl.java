package com.settlehub.debtservice.serviceImpl;

import com.settlehub.core.DTOs.DebtsDTO;
import com.settlehub.core.DTOs.TransactionRequestDTO;
import com.settlehub.debtservice.entities.Debt;
import com.settlehub.debtservice.entities.User;
import com.settlehub.debtservice.repositories.DebtsRepository;
import com.settlehub.debtservice.repositories.UserRepository;
import com.settlehub.debtservice.services.DebtService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class DebtServiceImpl implements DebtService {


    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DebtsRepository debtsRepository;

    @Override
    public Boolean createDebtEntries(TransactionRequestDTO transactionEventDTO) {
        log.info("TransactionRequestDTO Payload :: {}", transactionEventDTO);
        boolean isCreated = false;
        List<DebtsDTO> debtDtos = transactionEventDTO.getDebtList();
        List<Debt> debtsEntries = new ArrayList<>();
        Long payerId = transactionEventDTO.getPayerId();
        Long transactionId = transactionEventDTO.getTransactionId();
        User payedUser = userRepository.getUserById(payerId).orElseThrow(() -> new IllegalArgumentException("User Not Found With ID:" + payerId));
        for (DebtsDTO debtDTO : debtDtos) {
            Long participantId = debtDTO.getDebtorId();
            User participant = userRepository.getUserById(participantId).orElseThrow(() -> new IllegalArgumentException("User Not Found With ID:" + participantId));
            Debt debt = new Debt();
            debt.setAmountOwed(debtDTO.getAmountOwed());
            debt.setOwedBy(participant);
            debt.setOwedTo(payedUser);
            debt.setFkTransactionId(transactionId);
            debtsEntries.add(debt);
        }
        try {
            debtsRepository.bulkSave(debtsEntries);
            isCreated = true;
        } catch (Exception e) {
            log.error("Error while saving debt entries: {}", e.getMessage());
        }
        return isCreated;
    }
}
