package com.ragplatform.rag_backend.service;

import org.springframework.web.multipart.MultipartFile;

public interface DocumentService {
    String uploadFile(MultipartFile file) throws Exception;
}