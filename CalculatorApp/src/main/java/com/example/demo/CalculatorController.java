package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CalculatorController {

    @Autowired
    private CalculatorService calculatorService;

    // Serve the calculator page
    @GetMapping("/")
    public String home() {
        return "home";
    }

    // Process the calculation and redirect to result page
    @PostMapping("/calculate")
    public String calculate(@RequestParam("num1") double n1,
                            @RequestParam("num2") double n2,
                            @RequestParam("operation") String operation,
                            Model model) {
        double result = 0;

        switch (operation) {
            case "add":
                result = calculatorService.add(n1, n2);
                break;
            case "subtract":
                result = calculatorService.subtract(n1, n2);
                break;
            case "multiply":
                result = calculatorService.multiply(n1, n2);
                break;
            case "divide":
                if (n2 != 0) {
                    result = calculatorService.divide(n1, n2);
                } else {
                    model.addAttribute("error", "Division by zero is not allowed.");
                }
                break;
            default:
                model.addAttribute("error", "Invalid operation.");
        }

        model.addAttribute("num1", n1);
        model.addAttribute("num2", n2);
        model.addAttribute("operation", operation);
        model.addAttribute("result", result);

        return "result";
    }
}

