package org.ds.sta.aks.controller;


import org.ds.sta.aks.service.msgconsumer.SecondryKafkaConsumerListener;
import org.ds.sta.aks.service.msgproducer.KafkaProducerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
public class InfoController {

	private static final Logger LOGGER = LoggerFactory.getLogger(InfoController.class);
	
	@Value("${spring.application.name}")
	private String appInfo;
	
	
	//@Autowired
	//private OrderBackendService orderBackendService ;
	@Autowired
	private KafkaProducerService kafkaProducerSerice;
	
	@GetMapping("/appinfo")
	public String serviceInfo() {
		LOGGER.info("serviceInfo execution started {}",appInfo);
		return appInfo;
	}
	
    @PostMapping("/msg")
    public String sendMessage(@RequestBody String message) {
    	LOGGER.info("sendMessage started execution...");
    	try {
    		kafkaProducerSerice.sendMessage(message);
		} catch (Exception e) {
			LOGGER.error("Exception occur while sending message...");
		}
        return "Message sent: " + message;
    }
	
	
	

}
