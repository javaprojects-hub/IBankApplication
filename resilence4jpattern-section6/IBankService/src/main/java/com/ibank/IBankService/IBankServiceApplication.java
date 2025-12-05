package com.ibank.IBankService;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
@EnableFeignClients
@OpenAPIDefinition(info = @Info(title = "IBankService API", version = "1.0", description = "IBankService API"))
public class IBankServiceApplication {

	public static void main(String[] args) {
        SpringApplication.run(IBankServiceApplication.class, args);
        System.out.println("IBankServiceApplication started successfully");
	}

}
