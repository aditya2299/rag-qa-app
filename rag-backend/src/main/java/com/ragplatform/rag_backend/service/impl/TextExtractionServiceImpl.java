package com.ragplatform.rag_backend.service.impl;

import com.ragplatform.rag_backend.service.TextExtractionService;
import org.apache.tika.Tika;
import org.springframework.stereotype.Service;

@Service
public class TextExtractionServiceImpl implements TextExtractionService {

    private final Tika tika = new Tika();

    @Override
    public String extractText(String filePath) throws Exception {
        return tika.parseToString(new java.io.File(filePath));
    }
}