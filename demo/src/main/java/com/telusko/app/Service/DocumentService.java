package com.telusko.app.Service;
import java.io.IOException;
import java.util.*;
import org.springframework.web.multipart.MultipartFile;

import com.telusko.app.Entity.*;
public interface DocumentService {
    DocumentEntity uploadDocument(String text, MultipartFile file) throws IOException;
    void classifyDocument(DocumentEntity document);
    Map<String, Object> getClassificationResults(Long documentId);
}