package com.example.secondservice.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@Slf4j
@RestController
public class ExternalController {

    @GetMapping("/external")
    public Map<String, String> external() {
        log.info("second-service received /external request");
        return Map.of(
                "message", "hello from second-service",
                "service", "second-service"
        );
    }
}
