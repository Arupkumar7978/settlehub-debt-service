package com.settlehub.debtservice.serviceImpl;

import com.settlehub.core.DTOs.TransactionRequestDTO;
import com.settlehub.debtservice.services.KafkaConsumerHandler;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class TransactionEventHandler implements KafkaConsumerHandler<TransactionRequestDTO> {

    @Autowired
    private KafkaConsumerService kafkaConsumerService;

    @Value("${kafka.topic.transaction}")
    private String TRANSACTION_TOPIC;

    @PostConstruct
    public void init(){
        kafkaConsumerService.registerHandler(TRANSACTION_TOPIC, this);
    }

    @Override
    public void preProcess(TransactionRequestDTO message) {

    }

    @Override
    public void process(TransactionRequestDTO message) {

    }

    @Override
    public void postProcess(TransactionRequestDTO message) {

    }
}
