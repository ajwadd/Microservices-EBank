package com.ebank.gateway.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.time.Instant;
import java.util.Map;

@RestController
public class FallbackController {

    @RequestMapping("/fallback/contact-support")
    public Mono<ResponseEntity<Map<String, Object>>> contactSupport() {
        return Mono.just(ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(Map.of(
                "status", 503,
                "error", "Service Temporarily Unavailable",
                "message", "Downstream microservice is currently degraded. Circuit breaker fallback triggered.",
                "timestamp", Instant.now().toString()
        )));
    }
}
