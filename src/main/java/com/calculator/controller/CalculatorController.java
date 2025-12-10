package com.calculator.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class CalculatorController {

    @GetMapping("/add")
    public Map<String, Object> add(@RequestParam double a, @RequestParam double b) {
        return Map.of("operation", "add", "a", a, "b", b, "result", a + b);
    }

    @GetMapping("/subtract")
    public Map<String, Object> subtract(@RequestParam double a, @RequestParam double b) {
        return Map.of("operation", "subtract", "a", a, "b", b, "result", a - b);
    }

    @GetMapping("/multiply")
    public Map<String, Object> multiply(@RequestParam double a, @RequestParam double b) {
        return Map.of("operation", "multiply", "a", a, "b", b, "result", a * b);
    }

    @GetMapping("/divide")
    public Map<String, Object> divide(@RequestParam double a, @RequestParam double b) {
        if (b == 0) {
            return Map.of("error", "Division by zero not allowed");
        }
        return Map.of("operation", "divide", "a", a, "b", b, "result", a / b);
    }
}
