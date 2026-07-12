package org.ds.sta.aks.service;

import java.util.Date;

import org.ds.sta.aks.service.msgconsumer.SecondryKafkaConsumerListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;

@Service
@ConditionalOnProperty(name = "eventhub.enabled",havingValue = "true")
public class OrderBackendService {
	
	private static final Logger logger = LoggerFactory.getLogger(OrderBackendService.class);
    
	@PostConstruct
    public void init() {
		logger.info("OrderBackendService Bean initialized at: " + new Date());
    }
	
	public String getServiceInf() {
		return "OrderBackendService info";
	}
}
