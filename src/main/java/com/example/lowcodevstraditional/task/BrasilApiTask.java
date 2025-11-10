package com.example.lowcodevstraditional.task;

import com.example.lowcodevstraditional.service.BrasilApiService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class BrasilApiTask {

	private final BrasilApiService brasilApiService;

    public BrasilApiTask(BrasilApiService brasilApiService) {
        this.brasilApiService = brasilApiService;
    }

    @Scheduled(fixedRate = 300000)
	public void executarRequisicaoPeriodica() {
		String hora = LocalDateTime.now().toString();
		System.out.println("🕒 Execução agendada - " + hora);
		String resposta = brasilApiService.getPixParticipants();
		System.out.println("📡 Retorno da BrasilAPI:\n" + resposta + "\n");
	}
}
