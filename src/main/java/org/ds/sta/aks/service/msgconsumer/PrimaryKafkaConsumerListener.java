package org.ds.sta.aks.service.msgconsumer;

import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
@ConditionalOnProperty(name = "primarykafkaconsumer.enabled",havingValue = "true")
public class PrimaryKafkaConsumerListener {
	
	private static final Logger logger = LoggerFactory.getLogger(PrimaryKafkaConsumerListener.class);
	
	@PostConstruct
    public void init() {
    	logger.info("PrimaryKafkaConsumerListener Bean initialized at: " + new Date());
    }

    @KafkaListener(
        topics = "my-topic", 
        groupId = "my-group"
    )
    public void listen(@Payload String message) {
        logger.info("PrimaryKafkaConsumerListener Message received: {}", message);
    }
}