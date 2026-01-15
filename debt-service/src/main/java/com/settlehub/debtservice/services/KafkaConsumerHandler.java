package com.settlehub.debtservice.services;

public interface KafkaConsumerHandler<T> {
    void preProcess(T message);
    void process(T message);
    void postProcess(T message);
}
