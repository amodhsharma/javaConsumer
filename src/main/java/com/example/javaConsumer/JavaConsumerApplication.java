package com.example.javaConsumer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class JavaConsumerApplication {

	public static void main(String[] args) {
		SpringApplication.run(JavaConsumerApplication.class, args);
	}

		@Bean
	public RestTemplate createObject() {
		return new RestTemplate();
	}
}
