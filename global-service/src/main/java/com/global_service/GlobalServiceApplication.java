package com.global_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
//import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
//import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = "com.global_service.config")
@EnableDiscoveryClient
public class GlobalServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(GlobalServiceApplication.class, args);
	}

}
