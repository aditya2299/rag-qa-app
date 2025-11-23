package com.ragplatform.rag_backend.util;

import java.util.List;

public class PromptBuilder {

    public static String buildPrompt(List<String> chunks, String question) {

        StringBuilder ctx = new StringBuilder();
        for (String c : chunks) {
            ctx.append("- ").append(c).append("\n\n");
        }

        return """
                You are a helpful assistant. Use ONLY the context below to answer the question.
                Answer ONLY using the provided documents. If the answer is not in the documents, respond: 'I don't know.'

                Context:
                %s

                Question:
                %s

                Answer:
                """.formatted(ctx.toString(), question);
    }
}
