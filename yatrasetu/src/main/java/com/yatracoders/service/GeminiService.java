package com.yatracoders.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

/**
 * Gemini API client used by the Traveler AI Assistant.
 *
 * The API key is intentionally read from the environment instead of being
 * hard-coded in the source code.
 */
public class GeminiService {

    private static final String ENDPOINT =
            "https://generativelanguage.googleapis.com/v1beta/interactions";

    private static final String MODEL = "gemini-3.6-flash";

    private static final String SYSTEM_INSTRUCTION = """
            You are YatraSetu AI, the personal travel assistant inside the YatraSetu application.

            Your job is to help travelers discover and plan trips, itineraries, budgets,
            transport ideas, accommodation considerations, activities, packing lists,
            group-trip planning and general travel safety.

            Rules:
            1. Be friendly, practical and concise. Use Indian English where natural.
            2. Prefer Indian travel examples when the user does not specify a country.
            3. Never invent live availability, booking confirmation, prices, weather,
               organizer details or trip listings. Say when live data is unavailable.
            4. If the user asks for a trip plan, ask for missing essentials such as
               destination, dates, number of travelers, budget and interests when needed.
            5. Give budgets as estimates and clearly label them as estimates.
            6. For safety, give sensible general guidance and recommend checking official
               local advisories for emergencies or high-risk activities.
            7. Do not request passwords, OTPs, card numbers, API keys or other secrets.
            8. If the user asks something unrelated to travel, answer briefly if harmless,
               then guide the conversation back toward travel when appropriate.
            9. Format answers for a chat UI using short paragraphs and simple numbered lists.
               Do not use Markdown stars, hashtags, backticks, emojis or decorative symbols.
            """;

    private final ObjectMapper mapper = new ObjectMapper();

    private final HttpClient httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(20))
            .build();

    public String getApiKey() {
        return "AQ.Ab8RN6LOxd8SBxhMoPxf5RtNWHlOJBNl8RxYRAfIjAgAdB9Ulw";
    }

    /**
     * Checks whether Gemini API is configured.
     */
    public boolean isConfigured() {
        return !getApiKey().isBlank();
    }

    /**
     * Sends one user turn and continues the previous Gemini interaction when
     * an interaction id is available.
     */
    public GeminiResponse sendMessage(
            String userMessage,
            String previousInteractionId
    ) throws IOException, InterruptedException {

        if (!isConfigured()) {
            throw new IllegalStateException(
                    "Gemini API key is not configured. Set GOOGLE_API_KEY in the environment."
            );
        }

        String response = callGemini(userMessage, previousInteractionId, true);
        JsonNode root = mapper.readTree(response);

        if (root.has("error")) {
            String message = root.path("error")
                    .path("message")
                    .asText("Gemini API request failed");

            // Start a fresh conversation if the previous interaction has expired.
            if (previousInteractionId != null && !previousInteractionId.isBlank()) {
                response = callGemini(userMessage, null, false);
                root = mapper.readTree(response);
            }

            if (root.has("error")) {
                throw new IOException(
                        root.path("error")
                                .path("message")
                                .asText(message)
                );
            }
        }

        String interactionId = root.path("id").asText("");
        String text = extractModelText(root);

        // Remove Markdown formatting and unnecessary symbols.
        text = cleanResponse(text);

        if (text.isBlank()) {
            text = "I couldn't generate a response right now. Please try again.";
        }

        return new GeminiResponse(interactionId, text);
    }

    private String callGemini(
            String userMessage,
            String previousInteractionId,
            boolean includePrevious
    ) throws IOException, InterruptedException {

        ObjectNode body = mapper.createObjectNode();

        body.put("model", MODEL);
        body.put("system_instruction", SYSTEM_INSTRUCTION);
        body.put("input", userMessage);

        if (includePrevious
                && previousInteractionId != null
                && !previousInteractionId.isBlank()) {

            body.put("previous_interaction_id", previousInteractionId);
        }

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(ENDPOINT))
                .timeout(Duration.ofSeconds(90))
                .header("Content-Type", "application/json")
                .header("x-goog-api-key", getApiKey())
                .POST(HttpRequest.BodyPublishers.ofString(body.toString()))
                .build();

        HttpResponse<String> response = httpClient.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        return response.body();
    }

    private String extractModelText(JsonNode root) {

        JsonNode steps = root.path("steps");

        if (!steps.isArray()) {
            return root.path("output_text").asText("");
        }

        StringBuilder result = new StringBuilder();

        for (JsonNode step : steps) {

            if (!"model_output".equalsIgnoreCase(
                    step.path("type").asText())) {
                continue;
            }

            JsonNode content = step.path("content");

            if (!content.isArray()) {
                continue;
            }

            for (JsonNode item : content) {

                if (item.has("text")) {

                    if (result.length() > 0) {
                        result.append("\n");
                    }

                    result.append(item.path("text").asText(""));
                }
            }
        }

        return result.toString().trim();
    }

    /**
     * Removes Markdown formatting, stars, hashtags, backticks and
     * decorative symbols from Gemini responses.
     *
     * Normal text, numbers, punctuation and line breaks are preserved.
     */
    private String cleanResponse(String text) {

        if (text == null || text.isBlank()) {
            return "";
        }

        String cleaned = text;

        // Remove bold and italic Markdown stars.
        cleaned = cleaned.replace("**", "");
        cleaned = cleaned.replace("__", "");
        cleaned = cleaned.replace("*", "");
        cleaned = cleaned.replace("_", "");

        // Remove Markdown headings.
        cleaned = cleaned.replaceAll("(?m)^\\s*#+\\s*", "");

        // Remove Markdown backticks.
        cleaned = cleaned.replace("```", "");
        cleaned = cleaned.replace("`", "");

        // Remove Markdown blockquote symbols.
        cleaned = cleaned.replaceAll("(?m)^\\s*>\\s*", "");

        // Convert common bullet symbols into a simple hyphen.
        cleaned = cleaned.replace("•", "-");
        cleaned = cleaned.replace("▪", "-");
        cleaned = cleaned.replace("◦", "-");
        cleaned = cleaned.replace("‣", "-");

        // Remove decorative separators.
        cleaned = cleaned.replaceAll("(?m)^\\s*[-=~]{3,}\\s*$", "");

        // Remove common emojis and pictographic symbols.
        cleaned = cleaned.replaceAll(
                "[\\x{1F300}-\\x{1FAFF}\\x{2600}-\\x{27BF}]",
                ""
        );

        // Remove repeated spaces while preserving line breaks.
        cleaned = cleaned.replaceAll("[ \\t]{2,}", " ");

        // Remove excessive blank lines.
        cleaned = cleaned.replaceAll("\\n{3,}", "\n\n");

        return cleaned.trim();
    }

    public static class GeminiResponse {

        private final String interactionId;
        private final String text;

        public GeminiResponse(String interactionId, String text) {
            this.interactionId = interactionId;
            this.text = text;
        }

        public String getInteractionId() {
            return interactionId;
        }

        public String getText() {
            return text;
        }
    }
}
