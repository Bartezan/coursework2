package com.skypro.coursework2.model.service;

import com.skypro.coursework2.model.unit.Question;

import java.util.Collection;

public interface ExaminerService {
    Collection<Question> getJavaQuestion(int amount);

    Collection<Question> getMathQuestion(int amount);
}
