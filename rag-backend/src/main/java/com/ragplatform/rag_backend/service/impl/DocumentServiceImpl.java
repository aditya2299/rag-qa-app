package com.ragplatform.rag_backend.service.impl;

import com.ragplatform.rag_backend.entity.Document;
import com.ragplatform.rag_backend.repository.DocumentRepository;
import com.ragplatform.rag_backend.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DocumentServiceImpl implements DocumentService {

    private final DocumentRepository documentRepository;
    private final TextExtractionService textExtractionService;
    private final EmbeddingService embeddingService;
    private final PineconeService pineconeService;
    private final ChunkingService chunkingService;

    @Value("${file.upload-dir}")
    private String uploadDir;

    @Override
    public String uploadFile(MultipartFile file) throws Exception {
        // Ensure directory exists
        Files.createDirectories(Paths.get(uploadDir));

        String filePath = uploadDir + File.separator + file.getOriginalFilename();
        file.transferTo(new File(filePath));

        // 1. Extract text
        String extractedText = textExtractionService.extractText(filePath);

        // 2. Chunk text
        List<String> chunks = chunkingService.chunkText(extractedText, 1000);

        System.out.println("Extracted text length: " + extractedText.length());
        System.out.println("Generated chunks: " + chunks.size());

        // 3. Create and SAVE document first
        Document doc = Document.builder()
                .fileName(file.getOriginalFilename())
                .fileType(file.getContentType())
                .filePath(filePath)
                .uploadedAt(LocalDateTime.now())
                .build();

        doc = documentRepository.save(doc);
        Long documentId = doc.getId();

        // 4. Generate embeddings
        List<List<Float>> embeddings = embeddingService.generateEmbeddings(chunks);

        // 5. Save into Pinecone
        pineconeService.upsertVectors("default", embeddings, chunks, documentId);


        return "File uploaded successfully: " + file.getOriginalFilename();
    }
}
