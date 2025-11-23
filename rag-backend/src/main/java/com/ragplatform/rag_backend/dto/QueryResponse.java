package com.ragplatform.rag_backend.dto;

import java.util.List;

public class QueryResponse {
    private String answer;
    private List<String> context;

    public QueryResponse(String answer, List<String> context) {
        this.answer = answer;
        this.context = context;
    }

    public String getAnswer() {
        return answer;
    }

    public List<String> getContext() {
        return context;
    }
}
