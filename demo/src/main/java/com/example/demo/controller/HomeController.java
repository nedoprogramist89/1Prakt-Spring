package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller()
public class HomeController {

    @GetMapping({"/", "/home"})
    String home(Model model, @RequestParam(value = "NamePrint", required = false, defaultValue = "") String name) {
        model.addAttribute("name", name);
        return "home";
    }

    @PostMapping("/home")
    String toPrintText(Model model, @RequestParam(value = "NamePrint", required = false, defaultValue = "") String name) {
        model.addAttribute("name", name);
        return "home";
    }

    @GetMapping("/calc")
    String calc() {
        return "calc";
    }

    @PostMapping("/calc/calculate")
    String calculate(
            @RequestParam("a") double a,
            @RequestParam("b") double b,
            @RequestParam("op") String op
    ) {
        double result;
        switch (op) {
            case "add":
                result = a + b;
                break;
            case "sub":
                result = a - b;
                break;
            case "mul":
                result = a * b;
                break;
            case "div":
                result = b == 0 ? Double.NaN : a / b;
                break;
            default:
                result = Double.NaN;
        }
        return "redirect:/calc/result?result=" + result;
    }

    @GetMapping("/calc/result")
    String calcResult(Model model, @RequestParam("result") String result) {
        model.addAttribute("result", result);
        return "calc-result";
    }

    @GetMapping("/converter")
    String converter(Model model) {
        List<String> currencies = Arrays.asList("USD", "EUR", "RUB", "GBP");
        model.addAttribute("currencies", currencies);
        return "converter";
    }

    @PostMapping("/converter/convert")
    String convert(
            @RequestParam("amount") double amount,
            @RequestParam("from") String from,
            @RequestParam("to") String to
    ) {
        Map<String, Double> rates = new HashMap<>();
        rates.put("USD", 1.0);
        rates.put("EUR", 0.9);
        rates.put("RUB", 80.0);
        rates.put("GBP", 0.78);

        double inUsd = amount / rates.getOrDefault(from, 1.0);
        double converted = inUsd * rates.getOrDefault(to, 1.0);

        return "redirect:/converter/result?amount=" + amount + "&from=" + from + "&to=" + to + "&result=" + converted;
    }

    @GetMapping("/converter/result")
    String converterResult(
            Model model,
            @RequestParam("amount") String amount,
            @RequestParam("from") String from,
            @RequestParam("to") String to,
            @RequestParam("result") String result
    ) {
        model.addAttribute("amount", amount);
        model.addAttribute("from", from);
        model.addAttribute("to", to);
        model.addAttribute("result", result);
        return "converter-result";
    }

}
