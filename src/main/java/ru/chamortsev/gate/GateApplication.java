package ru.chamortsev.gate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = "ru.chamortsev.gate.client.api")
public class GateApplication {
	public static void main(String[] args) {
		SpringApplication.run(GateApplication.class, args);
	}
}