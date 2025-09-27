package com.skypro.coursework2.model.service;

import com.skypro.coursework2.model.exceptions.IncorrectNumberOfQuestionsInTicket;
import com.skypro.coursework2.model.unit.Question;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Service
public class ExaminerServiceImpl implements ExaminerService {

    private final JavaQuestionService javaQuestionService;
    private final MathQuestionService mathQuestionService;

    public ExaminerServiceImpl(JavaQuestionService javaQuestionService, MathQuestionService mathQuestionService) {
        this.javaQuestionService = javaQuestionService;
        this.mathQuestionService = mathQuestionService;
    }

    @Override
    public Collection<Question> getJavaQuestion(int amount) {
        List<Question> resultList = new ArrayList<>();
        if (javaQuestionService.getAll().size() < amount) {
            throw new IncorrectNumberOfQuestionsInTicket(amount, javaQuestionService.getAll().size());
        }
        for (int i = 0; i < amount; i++) {
            boolean temp = true;
            Question tempQuestion;
            while (temp) {
                tempQuestion = (javaQuestionService.getRandomQuestion());
                if (!resultList.contains(tempQuestion)) {
                    resultList.add(tempQuestion);
                    temp = false;
                }
            }
        }
        return resultList;
    }

    @Override
    public Collection<Question> getMathQuestion(int amount) {
        List<Question> resultList = new ArrayList<>();
        if (mathQuestionService.getAll().size() < amount) {
            throw new IncorrectNumberOfQuestionsInTicket(amount, mathQuestionService.getAll().size());
        }
        for (int i = 0; i < amount; i++) {
            boolean temp = true;
            Question tempQuestion;
            while (temp) {
                tempQuestion = (mathQuestionService.getRandomQuestion());
                if (!resultList.contains(tempQuestion)) {
                    resultList.add(tempQuestion);
                    temp = false;
                }
            }
        }
        return resultList;
    }
}
