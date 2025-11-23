package com.ragplatform.rag_backend.service.impl;

import com.ragplatform.rag_backend.service.ChunkingService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ChunkingServiceImpl implements ChunkingService {

    @Override
    public List<String> chunkText(String text, int chunkSize) {
        List<String> chunks = new ArrayList<>();

        text = text.replaceAll("\n+", "\n").trim();

        int length = text.length();
        for (int start = 0; start < length; start += chunkSize) {
            int end = Math.min(length, start + chunkSize);
            chunks.add(text.substring(start, end));
        }

        return chunks;
    }
}