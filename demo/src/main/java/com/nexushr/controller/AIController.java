package com.nexushr.controller;

import com.nexushr.service.HRInsightService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin("*")
public class AIController {

    private final HRInsightService hrInsightService;

    public AIController(HRInsightService hrInsightService) {
        this.hrInsightService = hrInsightService;
    }

    @PostMapping("/insights")
    public String getInsights(@RequestBody String employeeData) {
        return hrInsightService.generateEmployeeInsights(employeeData);
    }
}