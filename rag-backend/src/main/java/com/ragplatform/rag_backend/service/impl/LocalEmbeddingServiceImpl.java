package com.ragplatform.rag_backend.service.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ragplatform.rag_backend.service.EmbeddingService;
import okhttp3.*;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Service
@Primary
public class LocalEmbeddingServiceImpl implements EmbeddingService {

    private static final int BATCH_SIZE = 20; // adjust depending on chunk length
    private final OkHttpClient httpClient = new OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(180, TimeUnit.SECONDS)   // ← main fix
            .writeTimeout(180, TimeUnit.SECONDS)
            .build();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public List<List<Float>> generateEmbeddings(List<String> chunks) throws IOException {
        List<List<Float>> allEmbeddings = new ArrayList<>();

        // Batch request to avoid sending too many texts at once
        for (int start = 0; start < chunks.size(); start += BATCH_SIZE) {
            int end = Math.min(start + BATCH_SIZE, chunks.size());
            List<String> batch = chunks.subList(start, end);
            allEmbeddings.addAll(callLocalService(batch));
        }

        return allEmbeddings;
    }

    private List<List<Float>> callLocalService(List<String> batch) throws IOException {
        List<List<Float>> embeddings = new ArrayList<>();

        // Create JSON: { "texts": [ "chunk1", "chunk2", ... ] }
        String json = objectMapper.writeValueAsString(Map.of("texts", batch));
        RequestBody body = RequestBody.create(json, MediaType.get("application/json"));

        Request request = new Request.Builder()
                .url("http://127.0.0.1:5000/embed")
                .post(body)
                .build();

        try (Response response = httpClient.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("Unexpected code " + response);
            }

            JsonNode jsonNode = objectMapper.readTree(response.body().string());
            for (JsonNode vectorNode : jsonNode.get("embeddings")) {
                List<Float> vector = new ArrayList<>();
                vectorNode.forEach(v -> vector.add((float) v.asDouble()));
                embeddings.add(vector);
            }
        }

        return embeddings;
    }
}
