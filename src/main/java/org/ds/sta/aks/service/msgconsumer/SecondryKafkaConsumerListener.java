package org.ds.sta.aks.service.msgconsumer;

import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
@ConditionalOnProperty(name = "secondrykafkaconsumer.enabled",havingValue = "true")
public class SecondryKafkaConsumerListener {

    private static final Logger logger = LoggerFactory.getLogger(SecondryKafkaConsumerListener.class);
    
    @PostConstruct
    public void init() {
    	logger.info("SecondryKafkaConsumerListener Bean initialized at: " + new Date());
    }

    @KafkaListener(
        topics = "my-topic", 
        groupId = "my-group"
    )
    public void listen(@Payload String message) {
        logger.info("SecondryKafkaConsumerListener Message received: {}", message);
    }
}