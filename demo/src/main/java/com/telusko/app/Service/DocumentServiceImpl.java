package com.telusko.app.Service;
import jakarta.persistence.*;
import org.apache.pdfbox.pdmodel.*;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.Loader.*;
import lombok.*;
import lombok.RequiredArgsConstructor;
import java.util.*;
import java.util.stream.Collectors;
import java.io.IOException;

import org.springframework.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.*;
import org.springframework.web.multipart.MultipartFile;

import com.telusko.app.Entity.*;
import com.telusko.app.Repo.*;

@Service
@RequiredArgsConstructor
public class DocumentServiceImpl implements DocumentService {

	@Autowired
    private  DocumentRepository documentRepository;
	@Autowired
    private  TopicRepository topicRepository;
	@Autowired
    private  ClassifiedChunkRepository chunkRepository;
	@Override
	public DocumentEntity uploadDocument(String text, MultipartFile file) throws IOException {
		 String content = "";
	        if (file != null && !file.isEmpty()) {
	            if (file.getContentType().equals("application/pdf")) {
	                PDDocument pdfDoc = Loader.loadPDF(file.getBytes());
	                content = new PDFTextStripper().getText(pdfDoc);
	                pdfDoc.close();
	            } else {
	                content = new String(file.getBytes());
	            }
	        } else {
	            content = text;
	        }

	        DocumentEntity doc = new DocumentEntity();
	        doc.setOriginalText(content);
	        return documentRepository.save(doc);
	}
	

	    @Override
	    public void classifyDocument(DocumentEntity document) {
	        List<TopicEntity> topics = topicRepository.findAll();
	        // Split text into sentences using basic regex
	        String[] sentences = document.getOriginalText().split("(?<=[.!?])\\s+");

	        for (String sentence : sentences) {
	            TopicEntity bestTopic = null;
	            int maxScore = 0;

	            for (TopicEntity topic : topics) {
	                int currentScore = 0;
	                for (String keyword : topic.getKeywords()) {
	                    if (sentence.toLowerCase().contains(keyword.toLowerCase())) {
	                        currentScore++;
	                    }
	                }
	                if (currentScore > maxScore) {
	                    maxScore = currentScore;
	                    bestTopic = topic;
	                }		
	}
	        }
	    }
	@Override
	public Map<String, Object> getClassificationResults(Long documentId) {
		  List<ClassifiedChunkEntity> chunks = chunkRepository.findByDocumentId(documentId);
	        Map<Object, Long> distribution = chunks.stream()
	            .collect(Collectors.groupingBy(
	                c -> c.getAssignedTopic() != null ? c.getAssignedTopic().getTitle() : "Unclassified",
	                Collectors.counting()
	            ));

	        Map<String, Object> response = new HashMap<>();
	        response.put("documentId", documentId);
	        response.put("totalChunks", chunks.size());
	        response.put("topicDistribution", distribution);
	        return response;
	    }
		}

  
