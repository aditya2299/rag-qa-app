package com.ragplatform.rag_backend.service;

public interface LlmService {
    String generateAnswer(String prompt) throws Exception;
}
