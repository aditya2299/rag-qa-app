package com.ragplatform.rag_backend.service;

import java.util.List;

public interface ChunkingService {
    List<String> chunkText(String text, int chunkSize);
}