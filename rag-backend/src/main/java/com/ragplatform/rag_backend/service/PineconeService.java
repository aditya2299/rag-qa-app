package com.ragplatform.rag_backend.service;

import java.util.List;

public interface PineconeService {
    void upsertVectors(String namespace, List<List<Float>> vectors, List<String> chunkTexts, Long documentId);
    List<String> query(List<Float> vector, int topK);
}
