package com.caiorezende.currencyconverter.client.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ExchangerateHostLatestResponse(
        String base,
        String date,
        Map<String, Double> rates
) {}
