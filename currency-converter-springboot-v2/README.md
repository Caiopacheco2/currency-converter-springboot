# Currency Converter (Spring Boot + Frankfurter)

API de conversão de moedas com página HTML simples para seleção de moedas e valor.

## Tecnologias
- Java 17
- Spring Boot 3 (Web, Validation)
- Frankfurter (dados do BCE) — sem API key

## Como rodar
```bash
# Requisitos: JDK 17 + Maven
mvn spring-boot:run
# ou
mvn clean package && java -jar target/currency-converter-0.0.2-SNAPSHOT.jar
```

## Endpoints
- `GET /api/v1/symbols` — lista de moedas suportadas
- `GET /api/v1/convert?from=BRL&to=USD&amount=100`
- `POST /api/v1/convert` com JSON:
```json
{ "from": "BRL", "to": "USD", "amount": 100.0 }
```

## UI
A página estática em `src/main/resources/static/index.html` é servida em `http://localhost:8080/`.

## Estrutura
```
src/
  main/java/com/caiorezende/currencyconverter
    Application.java
    controller/ConversionController.java
    service/ConversionService.java
    client/ExchangeRateClient.java
    client/dto/ExchangerateHostLatestResponse.java
    model/ConversionRequest.java
    model/ConversionResponse.java
    config/ApiExceptionHandler.java
  main/resources/
    application.properties
    static/index.html
  test/java/com/caiorezende/currencyconverter/SmokeTest.java
```

## Próximos passos
- Cache de 60s para reduzir chamadas
- Swagger UI para documentação visual
- Histórico (H2/SQLite) com timestamp
- Dockerfile + GitHub Actions
