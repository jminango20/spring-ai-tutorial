# Spring AI + Ollama — Text Summarizer

Part 1 of a Spring AI tutorial series.

## Requirements

- Java 25
- Maven
- Ollama running locally

## Setup

Pull the model:

```bash
ollama pull mistral
```

Clone the repo, then run:

```bash
./mvnw spring-boot:run
```

The app starts on port `8081`.

## Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/chatAI/summarize` | Returns a plain text summary |
| POST | `/api/chatAI/summarizeRaw` | Returns the full ChatResponse object |
| POST | `/api/chatAI/summarizeValidation` | Validates input before calling the model |

All endpoints expect `Content-Type: text/plain` in the request body.

## Series

- Part 1: Ollama local setup + SYSTEM_PROMPT behavior (this repo)
- Part 2: Multiple providers (coming soon)
