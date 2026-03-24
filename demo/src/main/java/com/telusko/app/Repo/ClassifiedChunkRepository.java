package com.telusko.app.Repo;
import com.telusko.app.Entity.*;
import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClassifiedChunkRepository extends JpaRepository<ClassifiedChunkEntity, Long> {
    List<ClassifiedChunkEntity> findByDocumentId(Long documentId);
}