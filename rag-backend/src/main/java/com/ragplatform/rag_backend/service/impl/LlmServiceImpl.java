package com.ragplatform.rag_backend.service.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.openai.models.ChatModel;
import com.openai.models.chat.completions.ChatCompletion;
import com.openai.models.chat.completions.ChatCompletionCreateParams;
import com.ragplatform.rag_backend.service.LlmService;
import okhttp3.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Service
public class LlmServiceImpl implements LlmService {

    private final OpenAIClient client;
    private final OkHttpClient httpClient = new OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(180, TimeUnit.SECONDS)   // ← main fix
            .writeTimeout(180, TimeUnit.SECONDS)
            .build();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public LlmServiceImpl(@Value("${openai.api.key}") String openAIApiKey) {
        this.client = OpenAIOkHttpClient.builder()
                .apiKey(openAIApiKey)
                .build();
    }

    @Override
    public String generateAnswer(String input) throws Exception {

        // Create JSON request:  { "prompt": "..." }
        String json = objectMapper.writeValueAsString(Map.of("prompt", input));

        RequestBody body = RequestBody.create(
                json, MediaType.get("application/json")
        );

        Request request = new Request.Builder()
                .url("http://127.0.0.1:5000/generate")
                .post(body)
                .build();

        try (Response response = httpClient.newCall(request).execute()) {

            if (!response.isSuccessful()) {
                throw new IOException("LLM service error: " + response.code());
            }

            JsonNode jsonNode = objectMapper.readTree(response.body().string());

            // Expecting:  { "answer": "..." }
            return jsonNode.has("answer") ? jsonNode.get("answer").asText() : "No answer returned";
        }
    }

//    @Override
//    public String generateAnswer(String prompt) throws Exception {
//        // Build chat completion request
//        ChatCompletionCreateParams params = ChatCompletionCreateParams.builder()
//                .model(ChatModel.GPT_3_5_TURBO) // Or GPT_3_5_TURBO
//                .addUserMessage(prompt)
//                .temperature(0.2)
//                .maxTokens(500)
//                .build();
//
//        // Call OpenAI API
//        ChatCompletion completion = client.chat().completions().create(params);
//
//        // Safely extract generated text
//        return completion.choices().stream()
//                .findFirst()
//                .map(choice -> choice.message().content().orElse("No response from OpenAI"))
//                .orElse("No response from OpenAI");
//    }
}
