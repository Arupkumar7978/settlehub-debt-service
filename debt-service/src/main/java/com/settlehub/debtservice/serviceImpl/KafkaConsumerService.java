package com.settlehub.debtservice.serviceImpl;

import com.settlehub.debtservice.services.KafkaConsumerHandler;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@Slf4j
public class KafkaConsumerService {

   private final Map<String , KafkaConsumerHandler<?>> handlerMap = new HashMap<>();

    public <T> void  registerHandler(String topicName, KafkaConsumerHandler<T> handler){
        this.handlerMap.put(topicName, handler);
    }

//    @KafkaListener(topics = "${kafka.topic.transaction}" , groupId = "${kafka.consumer.groupId}", containerFactory = "kafkaListenerContainerFactory")
//    public void eventListener (Object message, @Header(KafkaHeaders.RECEIVED_TOPIC) String topicName){
//        log.info("KAFKA Message Consumed : {}", message);
//        ConsumerRecord receivedMessage = (ConsumerRecord) message;
//        KafkaConsumerHandler handler = handlerMap.get(topicName);
//        handler.preProcess(message);
//        handler.process(message);
//        handler.postProcess(message);
//    }
}
