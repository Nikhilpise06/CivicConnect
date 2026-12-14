
package com.complaint.complaint_management.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class AISummaryService {

    private final RestClient restClient;

    private final String apiKey;

    @Value("${groq.api.model}")
    private String model;

    public AISummaryService(
            @Value("${groq.api.key}") String apiKey) {

        this.apiKey = apiKey;

        this.restClient = RestClient.create(
                "https://api.groq.com/openai/v1"
        );
    }

    public String generateSummary(String description) {

        if (description == null || description.isBlank()) {
            return "Summary unavailable";
        }

        // Prepare request body
        Map<String, Object> requestBody = Map.of(
                "model", model,
                "temperature", 0.2,
                "max_completion_tokens", 500,
                "include_reasoning", false,

                "messages", List.of(

                        Map.of(
                                "role", "system",
                                "content", """
                                    You are an AI complaint summarization assistant.

                                    Rules:
                                    1. Generate a short summary in English.
                                    2. Keep it within 20-30 words.
                                    3. Mention the main problem.
                                    4. Preserve important information.
                                    5. Do not add extra information.
                                    6. Return only the summary.
                                    """
                        ),

                        Map.of(
                                "role", "user",
                                "content", description
                        )
                )
        );

        // Send request to Groq API
        Map<String, Object> response = restClient
                .post()
                .uri("/chat/completions")
                .header(
                        HttpHeaders.AUTHORIZATION,
                        "Bearer " + apiKey
                )
                .contentType(MediaType.APPLICATION_JSON)
                .body(requestBody)
                .retrieve()
                .body(new ParameterizedTypeReference<
                        Map<String, Object>>() {});

        if (response == null) {
            throw new IllegalStateException(
                    "Empty response from Groq"
            );
        }

        // Extract choices
        Object choicesObject = response.get("choices");

        if (!(choicesObject instanceof List<?> choices)
                || choices.isEmpty()) {

            throw new IllegalStateException(
                    "No summary received from Groq. Response: "
                            + response
            );
        }

        // Extract first choice
        Object firstChoice = choices.get(0);

        if (!(firstChoice instanceof Map<?, ?> choiceMap)) {
            throw new IllegalStateException(
                    "Invalid choice response"
            );
        }

        // Check finish reason
        Object finishReason = choiceMap.get("finish_reason");

        System.out.println("Groq Finish Reason: " + finishReason);

        // Extract message
        Object messageObject = choiceMap.get("message");

        if (!(messageObject instanceof Map<?, ?> messageMap)) {
            throw new IllegalStateException(
                    "Invalid message response"
            );
        }

        // Extract generated summary
        Object contentObject = messageMap.get("content");

        if (!(contentObject instanceof String summary)
                || summary.isBlank()) {

            throw new IllegalStateException(
                    "Generated summary is empty. Message: "
                            + messageMap
            );
        }

        return summary.trim();
    }
}
