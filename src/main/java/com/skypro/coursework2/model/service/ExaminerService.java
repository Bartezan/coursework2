package com.skypro.coursework2.model.service;

import com.skypro.coursework2.model.unit.Question;

import java.util.Collection;

public interface ExaminerService {
    Collection<Question> getQuestion(int amount);
}
