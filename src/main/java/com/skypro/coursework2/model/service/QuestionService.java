package com.skypro.coursework2.model.service;

import com.skypro.coursework2.model.unit.Question;

import java.util.Collection;

public interface QuestionService {
    boolean add(String question, String answer);

    boolean add(Question question);

    boolean remove(Question question);

    Collection<Question> getAll();

    Question getRandomQuestion();
}
