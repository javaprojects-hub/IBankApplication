package com.ibank.IBankService;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
public class IBankServiceApplication {

	public static void main(String[] args) {
        SpringApplication.run(IBankServiceApplication.class, args);
        System.out.println("IBankServiceApplication started successfully");
	}

}
