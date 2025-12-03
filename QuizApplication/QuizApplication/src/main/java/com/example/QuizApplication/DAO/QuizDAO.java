package com.example.QuizApplication.DAO;

import com.example.QuizApplication.Entity.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuizDAO extends JpaRepository<Quiz, Integer> {
}
