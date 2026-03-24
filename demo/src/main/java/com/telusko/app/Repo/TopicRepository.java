package com.telusko.app.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.telusko.app.Entity.*;

@Repository
public interface TopicRepository extends JpaRepository<TopicEntity, Long> {}
