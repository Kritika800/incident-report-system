package com.telusko.app.Entity;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data

@AllArgsConstructor
@NoArgsConstructor
public class DocumentEntity {
    public Long getId() {
		return id;
	}

	public String getOriginalText() {
		return originalText;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setOriginalText(String originalText) {
		this.originalText = originalText;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Lob
    @Column(columnDefinition = "LONGTEXT")
    private String originalText;

    private LocalDateTime createdAt = LocalDateTime.now();
}
