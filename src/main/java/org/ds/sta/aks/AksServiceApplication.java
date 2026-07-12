package org.ds.sta.aks;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class AksServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(AksServiceApplication.class, args);
	}

}
