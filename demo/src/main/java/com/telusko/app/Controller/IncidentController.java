package com.telusko.app.Controller;

import java.io.IOException;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties.Retry.Topic;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.telusko.app.Entity.DocumentEntity;
import com.telusko.app.Entity.TopicEntity;
import com.telusko.app.Repo.TopicRepository;
import com.telusko.app.Service.DocumentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class IncidentController {

	@Autowired
    private  DocumentService documentService;
	@Autowired
    private TopicRepository topicRepository;

    // 1. Topic Management
    @PostMapping("/topics")
    public ResponseEntity<TopicEntity> createTopic(@RequestBody TopicEntity topic) {
        return ResponseEntity.ok(topicRepository.save(topic));
    }

    // 2. Document Upload & Auto-Process
    @PostMapping("/documents/upload")
    public ResponseEntity<Map<String, Object>> upload(
            @RequestParam(required = false) String rawText,
            @RequestParam(required = false) MultipartFile file) throws IOException {
        
        DocumentEntity doc = documentService.uploadDocument(rawText, file);
        documentService.classifyDocument(doc);
        
        return ResponseEntity.ok(Map.of("message", "Processed", "documentId", doc.getId()));
    }

    // 3. Get Summary Analytics
    @GetMapping("/documents/{id}/summary")
    public ResponseEntity<Map<String, Object>> getSummary(@PathVariable Long id) {
        return ResponseEntity.ok(documentService.getClassificationResults(id));
    }
}
