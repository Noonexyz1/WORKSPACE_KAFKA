package com.consumer.listeners;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.KafkaListener;

//Se nesecita que se injectes, por que en algun lado, kafka lo necesita
@Configuration
public class KafkaConsumerListener {

    private Logger LOGGER = LoggerFactory.getLogger(KafkaConsumerListener.class);

    @KafkaListener(
            topics = {"topic-de-prueba"},
            groupId = "my-group-id")
    public void listener(String message){
        LOGGER.info("Received message: " + message);
    }
}
