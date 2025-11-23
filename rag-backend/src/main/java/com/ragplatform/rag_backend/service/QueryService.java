package com.ragplatform.rag_backend.service;

import com.ragplatform.rag_backend.dto.QueryResponse;

public interface QueryService {
    QueryResponse query(String question, int topK) throws Exception;
}
