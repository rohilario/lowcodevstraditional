package com.example.lowcodevstraditional.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;

@Service
public class BrasilApiService {

	private static final String API_URL = "https://brasilapi.com.br/api/pix/v1/participants";

	public String getPixParticipants() {
		try {
			RestTemplate restTemplate = new RestTemplate();
			ResponseEntity<String> response = restTemplate.getForEntity(API_URL, String.class);
			return response.getBody();
		} catch (Exception e) {
			return "❌ Erro ao consumir BrasilAPI: " + e.getMessage();
		}
	}
}
