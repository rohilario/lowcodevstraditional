package com.example.lowcodevstraditional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class LowcodeVsTraditionalApplication {

	public static void main(String[] args) {
		SpringApplication.run(LowcodeVsTraditionalApplication.class, args);
		System.out.println("✅ Aplicação tradicional iniciada com sucesso!");
	}
}
