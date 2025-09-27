package com.skypro.coursework2.model.repository;

import com.skypro.coursework2.model.unit.Question;

import java.util.Collection;

public interface QuestionRepository {
    boolean add(String question, String answer);

    boolean remove(Question question);

    Collection<Question> getAll();

    Question getQuestion(int i);
}
