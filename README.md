# Low-Code vs Desenvolvimento Tradicional

Comparação prática entre desenvolvimento tradicional (Spring Boot) e automação low-code (N8N) na realização de uma tarefa de integração simples: consultar periodicamente a API pública de participantes do sistema PIX da **BrasilAPI**.

Este projeto faz parte de um Trabalho de Conclusão de Curso (TCC) com o objetivo de analisar diferenças de arquitetura, manutenção, esforço de desenvolvimento e flexibilidade entre as duas abordagens.

---

## 📌 Objetivo da Aplicação
Ambas as soluções executam a mesma tarefa:

Consultar periodicamente a seguinte API pública:

```
GET https://brasilapi.com.br/api/pix/v1/participants
```

Esta API retorna a lista de instituições participantes do sistema PIX.

O resultado é exibido no console.

- No **desenvolvimento tradicional**, isso é feito utilizando **Spring Boot** com **@Scheduled**.
- No **low-code**, isso é feito utilizando um workflow no **N8N**.

O intervalo configurado é de **5 minutos** em ambas as abordagens, garantindo equivalência no experimento.

---

## 🧱 Estrutura do Repositório

```
lowcodevstraditional/
 ├─ springboot-app/       # Projeto tradicional em Java com Spring Boot
 ├─ n8n-workflow/         # Workflow JSON do N8N
 └─ README.md             # Este arquivo
```

---

## 🚀 Tecnologias Utilizadas

| Abordagem | Tecnologia | Finalidade |
|----------|------------|------------|
| Desenvolvimento Tradicional | Java + Spring Boot | Agendamento e consumo da API |
| Low-Code | N8N | Automação visual e orquestração de workflow |
| Geral | BrasilAPI (PIX) | API pública utilizada para consulta |

---

## 🧩 Resultados Observados

| Critério | Spring Boot | N8N (Low-Code) |
|--------|-------------|----------------|
| Complexidade Inicial | Maior (configuração de projeto) | Menor (arrastar e conectar nós) |
| Curva de Aprendizado | Média/Alta | Baixa |
| Controle e Flexibilidade | Alto | Médio |
| Manutenção | Exige conhecimento técnico | Simples, visual |
| Implantação | Requer ambiente configurado | Pode ser hospedado facilmente via Docker |

---

## 🐳 Executando o Projeto

### Spring Boot
Dentro da pasta `springboot-app`:

```
mvn spring-boot:run
```

### N8N via Docker
Dentro da pasta `n8n-workflow`:

```
docker-compose up -d
```

Importe o arquivo `.json` dentro da interface do N8N.

---

## 📚 Referências

- BrasilAPI (PIX): https://brasilapi.com.br/docs#tag/PIX
- Documentação Spring Boot Scheduling: https://docs.spring.io/spring-framework/reference/integration/scheduling.html
- N8N Automação Low-Code: https://n8n.io

---

## 👤 Autor
Projeto desenvolvido por Rodrigo Hilário como parte de Trabalho de Conclusão de Curso.

