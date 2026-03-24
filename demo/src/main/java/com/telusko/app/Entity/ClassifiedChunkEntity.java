package com.telusko.app.Entity;
import com.telusko.app.Entity.*;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Data

@AllArgsConstructor
@NoArgsConstructor
public class ClassifiedChunkEntity {
    public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public DocumentEntity getDocument() {
		return document;
	}

	public void setDocument(DocumentEntity document) {
		this.document = document;
	}

	public String getTextChunk() {
		return textChunk;
	}

	public void setTextChunk(String textChunk) {
		this.textChunk = textChunk;
	}

	public TopicEntity getAssignedTopic() {
		return assignedTopic;
	}

	public void setAssignedTopic(TopicEntity assignedTopic) {
		this.assignedTopic = assignedTopic;
	}

	public int getConfidenceScore() {
		return confidenceScore;
	}

	public void setConfidenceScore(int confidenceScore) {
		this.confidenceScore = confidenceScore;
	}

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private DocumentEntity document;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String textChunk;

    @ManyToOne
    private TopicEntity assignedTopic; // Nullable means "Unclassified"

    private int confidenceScore;
}