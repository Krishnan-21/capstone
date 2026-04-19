package com.aibootcamp.capstone.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.metadata.Usage;
import org.springframework.stereotype.Service;

@Service
public class LogTokenService {

    Logger logger = LoggerFactory.getLogger(LogTokenService.class);

    public void logTokenUsage(String prompt, Usage usage) {
        long promptTokens = usage.getPromptTokens();
        long completionTokens = usage.getCompletionTokens();
        long totalTokens = usage.getTotalTokens();

        // Estimate cost (GPT-4o-mini pricing: $0.15/1M input, $0.60/1M output)
        double inputCost = (promptTokens / 1_000_000.0) * 0.15;
        double outputCost = (completionTokens / 1_000_000.0) * 0.60;
        double totalCost = inputCost + outputCost;

        logger.info("┌─────────────────────────────────────────────────────");
        logger.info("│ TOKEN USAGE REPORT");
        logger.info("├─────────────────────────────────────────────────────");
        logger.info("│ Prompt Tokens     : {}", promptTokens);
        logger.info("│ Completion Tokens : {}", completionTokens);
        logger.info("│ Total Tokens      : {}", totalTokens);
        logger.info("│ Est. Cost         : ${} (input: ${}, output: ${})",
                String.format("%.6f", totalCost),
                String.format("%.6f", inputCost),
                String.format("%.6f", outputCost));
        logger.info("└─────────────────────────────────────────────────────");
    }
}
