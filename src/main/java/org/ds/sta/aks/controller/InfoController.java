package org.ds.sta.aks.controller;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
public class InfoController {

	@Value("${spring.application.name}")
	private String appInfo;
	
	
	@GetMapping("/info")
	public String serviceInfo() {
		//String javaVersion = System.getProperty("java.version");
		System.out.printf("serviceInfo execution started {}",appInfo);
		return appInfo;
	}
	

}
