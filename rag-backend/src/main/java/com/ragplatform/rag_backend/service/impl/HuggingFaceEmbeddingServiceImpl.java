package com.ragplatform.rag_backend.service.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ragplatform.rag_backend.service.EmbeddingService;
import okhttp3.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class HuggingFaceEmbeddingServiceImpl implements EmbeddingService {

    @Value("${huggingface.api.token}")
    private String hfApiToken;

    @Value("${huggingface.model}")
    private String hfModel; // e.g., "sentence-transformers/all-MiniLM-L6-v2"

    private static final int BATCH_SIZE = 20; // adjust depending on chunk length

    private final OkHttpClient httpClient = new OkHttpClient();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public List<List<Float>> generateEmbeddings(List<String> chunks) throws IOException {
        List<List<Float>> allEmbeddings = new ArrayList<>();

        for (int start = 0; start < chunks.size(); start += BATCH_SIZE) {
            int end = Math.min(start + BATCH_SIZE, chunks.size());
            List<String> batch = chunks.subList(start, end);
            allEmbeddings.addAll(callHuggingFace(batch));
        }

        return allEmbeddings;
    }

    private List<List<Float>> callHuggingFace(List<String> batch) throws IOException {
        List<List<Float>> embeddings = new ArrayList<>();

        // Create JSON body: { "inputs": [ "text1", "text2", ... ] }
        RequestBody body = RequestBody.create(
                objectMapper.writeValueAsString(
                        objectMapper.createObjectNode().putPOJO("inputs", batch)
                ),
                MediaType.parse("application/json")
        );

        Request request = new Request.Builder()
                .url("https://api-inference.huggingface.co/models/" + hfModel)
                .addHeader("Authorization", "Bearer " + hfApiToken)
                .post(body)
                .build();

        try (Response response = httpClient.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("Unexpected code " + response);
            }

            JsonNode json = objectMapper.readTree(response.body().string());

            // The response is an array of arrays: [[...],[...],...]
            for (JsonNode vectorNode : json) {
                List<Float> vector = new ArrayList<>();
                vectorNode.forEach(v -> vector.add((float) v.asDouble()));
                embeddings.add(vector);
            }
        }

        return embeddings;
    }
}
