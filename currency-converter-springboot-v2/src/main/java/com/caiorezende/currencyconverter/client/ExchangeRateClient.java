package com.caiorezende.currencyconverter.client;

import com.caiorezende.currencyconverter.client.dto.ExchangerateHostLatestResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.Map;

@Component
public class ExchangeRateClient {

    private final RestClient http;
    private final String baseUrl;

    public ExchangeRateClient(@Value("${fx.base-url}") String baseUrl) {
        this.http = RestClient.create();
        this.baseUrl = baseUrl;
    }

    public double getRate(String from, String to) {
        String f = from.toUpperCase();
        String t = to.toUpperCase();

        String url = UriComponentsBuilder.fromHttpUrl(baseUrl + "/latest")
                .queryParam("base", f)
                .queryParam("symbols", t)
                .toUriString();

        ExchangerateHostLatestResponse resp = http.get()
                .uri(url)
                .retrieve()
                .body(ExchangerateHostLatestResponse.class);

        if (resp == null || resp.rates() == null || !resp.rates().containsKey(t)) {
            throw new RuntimeException("Não foi possível obter cotações para " + f + "->" + t);
        }

        return resp.rates().get(t);
    }

    public Map<String, String> listSymbols() {
        String url = baseUrl + "/currencies";
        return http.get()
                .uri(url)
                .retrieve()
                .body(new ParameterizedTypeReference<Map<String, String>>() {});
    }
}
