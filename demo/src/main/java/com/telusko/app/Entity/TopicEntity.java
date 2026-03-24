package com.telusko.app.Entity;
import jakarta.persistence.*;
import java.util.*;
import lombok.Data;
import lombok.*;

@Entity
@Data

@AllArgsConstructor
@NoArgsConstructor
public class TopicEntity {

	    public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public List<String> getKeywords() {
		return keywords;
	}

	public void setKeywords(List<String> keywords) {
		this.keywords = keywords;
	}

		@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	    
	    private String title;

	    @ElementCollection
	    private List<String> keywords;
}
