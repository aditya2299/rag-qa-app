package com.ragplatform.rag_backend.service.impl;

import com.ragplatform.rag_backend.dto.QueryResponse;
import com.ragplatform.rag_backend.service.EmbeddingService;
import com.ragplatform.rag_backend.service.LlmService;
import com.ragplatform.rag_backend.service.PineconeService;
import com.ragplatform.rag_backend.service.QueryService;
import com.ragplatform.rag_backend.util.PromptBuilder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QueryServiceImpl implements QueryService {

    private final EmbeddingService embeddingService; // now uses local embedding
    private final PineconeService pineconeService;
    private final LlmService llmService;

    public QueryServiceImpl(
            EmbeddingService embeddingService,
            PineconeService pineconeService,
            LlmService llmService
    ) {
        this.embeddingService = embeddingService;
        this.pineconeService = pineconeService;
        this.llmService = llmService;
    }

    @Override
    public QueryResponse query(String question, int topK) throws Exception {

        // 1️⃣ Generate embedding for the question using local model
        List<Float> queryVector = embeddingService.generateEmbeddings(List.of(question)).get(0);

        // 2️⃣ Search Pinecone for top-K similar vectors
        List<String> matchedChunks = pineconeService.query(queryVector, topK);

        // 3️⃣ Build prompt
        String prompt = PromptBuilder.buildPrompt(matchedChunks, question);

        // 4️⃣ Call LLM (local Flask or OpenAI)
        String answer = llmService.generateAnswer(prompt);

        return new QueryResponse(answer, matchedChunks);
    }
}
