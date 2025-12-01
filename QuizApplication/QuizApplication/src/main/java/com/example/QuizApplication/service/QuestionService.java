package com.example.QuizApplication.service;

import com.example.QuizApplication.DAO.QuestionDAO;
import com.example.QuizApplication.Entity.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {

    @Autowired
    QuestionDAO questionDAO;

    public List<Question> getAllQuestions() {
        return questionDAO.findAll();
    }

}
