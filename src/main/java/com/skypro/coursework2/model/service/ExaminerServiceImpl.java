package com.skypro.coursework2.model.service;

import com.skypro.coursework2.model.exceptions.IncorrectNumberOfQuestionsInTicket;
import com.skypro.coursework2.model.unit.Question;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class ExaminerServiceImpl implements ExaminerService {

    private final Map<String, QuestionService> questionServiceMap;

    public ExaminerServiceImpl(Map<String, QuestionService> questionServiceMap) {
        this.questionServiceMap = questionServiceMap;
    }


    @Override
    public Collection<Question> getJavaQuestion(int amount) {
        return getQusetionsFromService("javaQuestionService", amount);
    }

    @Override
    public Collection<Question> getMathQuestion(int amount) {
        return getQusetionsFromService("mathQuestionService", amount);
    }

    private Collection<Question> getQusetionsFromService(String serviceName, int amount) {
        QuestionService service = questionServiceMap.get(serviceName);
        if (service == null) {
            throw new IllegalArgumentException("Service not found: " + serviceName);
        }

        List<Question> resultList = new ArrayList<>();
        if (!serviceName.equals("mathQuestionService")) {
            if (service.getAll().size() < amount) {
                throw new IncorrectNumberOfQuestionsInTicket(amount, service.getAll().size());
            }
        }
        for (int i = 0; i < amount; i++) {
            boolean temp = true;
            Question tempQuestion;
            while (temp) {
                tempQuestion = (service.getRandomQuestion());
                if (!resultList.contains(tempQuestion)) {
                    resultList.add(tempQuestion);
                    temp = false;
                }
            }
        }
        return resultList;
    }
}
