package com.skypro.coursework2.model.service;

import com.skypro.coursework2.model.exceptions.IncorrectCallGetRandomQuestionBCQuestionServiceEmpty;
import com.skypro.coursework2.model.exceptions.MethodNotAvailable;
import com.skypro.coursework2.model.unit.Question;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Random;

@Service
@Qualifier("mathQuestionService")
public class MathQuestionService implements QuestionService {
//    private final MathQuestionRepository mathQuestionRepository;

//    public MathQuestionService(MathQuestionRepository mathQuestionRepository) {
//        this.mathQuestionRepository = mathQuestionRepository;
//    }

    @Override
    public boolean add(String question, String answer) {
        throw new MethodNotAvailable();
//        return mathQuestionRepository.add(question, answer);
    }

    @Override
    public boolean remove(Question question) {
        throw new MethodNotAvailable();
//        return mathQuestionRepository.remove(question);
    }

    @Override
    public Collection<Question> getAll() {
        throw new MethodNotAvailable();
//        return mathQuestionRepository.getAll();
    }

    @Override
    public Question getRandomQuestion() {
        Random random = new Random();

        int a = random.nextInt(100) + 1;
        int b = random.nextInt(100) + 1;

        String[] operators = {"+", "-", "*", "/"};
        String operator = operators[random.nextInt(operators.length)];

        String question = a + " " + operator + " " + b;
        String answer = switch (operator) {
            case "+" -> String.valueOf(a + b);
            case "-" -> String.valueOf(a - b);
            case "*" -> String.valueOf(a * b);
            case "/" -> String.valueOf((float) a / b);
            default -> throw new IllegalStateException("Unexpected value: " + operator);
        };
        return new Question(question, answer);
    }
}
