package com.ragplatform.rag_backend.service;

import java.util.List;

public interface EmbeddingService {
    List<List<Float>> generateEmbeddings(List<String> chunks) throws Exception;
}