package com.caiorezende.currencyconverter.model;

public record ConversionResponse(
        String from,
        String to,
        double amount,
        double rate,
        double result
) {}
