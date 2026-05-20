package com.nexushr.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class HRInsightService {

    private final ChatClient chatClient;

    public HRInsightService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String generateEmployeeInsights(String employeeData) {

        String prompt = """
                Analyze the following employee performance data
                and provide:
                
                1. Attrition risk
                2. Skill gap analysis
                3. Performance improvement suggestions
                4. Employee engagement score
                
                Employee Data:
                """ + employeeData;

        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }
}