package com.ragplatform.rag_backend.service.impl;

import com.openai.models.embeddings.CreateEmbeddingResponse;
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.embeddings.EmbeddingCreateParams;
import com.ragplatform.rag_backend.service.EmbeddingService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmbeddingServiceImpl implements EmbeddingService {

    @Value("${openai.api.key}")
    private String openAIApiKey;

    private final OpenAIClient client;

    public EmbeddingServiceImpl(@Value("${openai.api.key}") String openAIApiKey) {
        this.client = OpenAIOkHttpClient.builder()
                .apiKey(openAIApiKey)
                .build();
    }

    private static final int BATCH_SIZE = 100;  // safe limit

    @Override
    public List<List<Float>> generateEmbeddings(List<String> chunks) throws Exception {

        List<List<Float>> allVectors = new ArrayList<>();

        for (int i = 0; i < chunks.size(); i += BATCH_SIZE) {

            int end = Math.min(i + BATCH_SIZE, chunks.size());
            List<String> batch = chunks.subList(i, end);

            EmbeddingCreateParams params = EmbeddingCreateParams.builder()
                    .model("text-embedding-3-large")
                    .input(EmbeddingCreateParams.Input.ofArrayOfStrings(batch))
                    .build();

            CreateEmbeddingResponse response = client.embeddings().create(params);

            response.data().forEach(item -> allVectors.add(item.embedding()));

            Thread.sleep(200); // prevents 429 errors
        }

        return allVectors;
    }
}
