package com.caiorezende.currencyconverter.service;

import com.caiorezende.currencyconverter.client.ExchangeRateClient;
import com.caiorezende.currencyconverter.model.ConversionRequest;
import com.caiorezende.currencyconverter.model.ConversionResponse;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ConversionService {

    private final ExchangeRateClient client;

    public ConversionService(ExchangeRateClient client) {
        this.client = client;
    }

    public ConversionResponse convert(ConversionRequest request) {
        double rate = client.getRate(request.from(), request.to());
        double result = request.amount() * rate;
        return new ConversionResponse(request.from(), request.to(), request.amount(), rate, result);
    }

    public Map<String, String> symbols() {
        return client.listSymbols();
    }
}
