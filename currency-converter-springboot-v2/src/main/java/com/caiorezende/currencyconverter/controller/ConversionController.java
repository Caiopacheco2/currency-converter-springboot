package com.caiorezende.currencyconverter.controller;

import com.caiorezende.currencyconverter.model.ConversionRequest;
import com.caiorezende.currencyconverter.model.ConversionResponse;
import com.caiorezende.currencyconverter.service.ConversionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class ConversionController {

    private final ConversionService service;

    public ConversionController(ConversionService service) {
        this.service = service;
    }

    @GetMapping("/convert")
    public ResponseEntity<ConversionResponse> convertGet(
            @RequestParam("from") String from,
            @RequestParam("to") String to,
            @RequestParam("amount") double amount
    ) {
        ConversionRequest req = new ConversionRequest(from, to, amount);
        return ResponseEntity.ok(service.convert(req));
    }

    @PostMapping("/convert")
    public ResponseEntity<ConversionResponse> convertPost(@Valid @RequestBody ConversionRequest request) {
        return ResponseEntity.ok(service.convert(request));
    }

    @GetMapping("/symbols")
    public ResponseEntity<Map<String, String>> symbols() {
        return ResponseEntity.ok(service.symbols());
    }
}
