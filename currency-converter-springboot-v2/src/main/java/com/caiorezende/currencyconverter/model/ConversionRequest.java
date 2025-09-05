package com.caiorezende.currencyconverter.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record ConversionRequest(
        @NotBlank @Pattern(regexp = "^[A-Za-z]{3}$", message = "Use o código ISO 4217, ex: USD, BRL") String from,
        @NotBlank @Pattern(regexp = "^[A-Za-z]{3}$", message = "Use o código ISO 4217, ex: USD, BRL") String to,
        @Min(value = 0, message = "amount deve ser >= 0") double amount
) {}
