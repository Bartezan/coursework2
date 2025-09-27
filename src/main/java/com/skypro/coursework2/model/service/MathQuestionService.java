package com.skypro.coursework2.model.service;

import com.skypro.coursework2.model.exceptions.IncorrectCallGetRandomQuestionBCQuestionServiceEmpty;
import com.skypro.coursework2.model.repository.MathQuestionRepository;
import com.skypro.coursework2.model.unit.Question;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Random;

@Service
public class MathQuestionService implements QuestionService {
    private final MathQuestionRepository mathQuestionRepository;

    public MathQuestionService(MathQuestionRepository mathQuestionRepository) {
        this.mathQuestionRepository = mathQuestionRepository;
    }

    @Override
    public boolean add(String question, String answer) {
        return mathQuestionRepository.add(question, answer);
    }

    @Override
    public boolean remove(Question question) {
        return mathQuestionRepository.remove(question);
    }

    @Override
    public Collection<Question> getAll() {
        return mathQuestionRepository.getAll();
    }

    @Override
    public Question getRandomQuestion() {
        if (mathQuestionRepository.getAll().isEmpty()) {
            throw new IncorrectCallGetRandomQuestionBCQuestionServiceEmpty();
        }
        Random random = new Random();
        int randomNumber = random.nextInt(mathQuestionRepository.getAll().size());
        return mathQuestionRepository.getQuestion(randomNumber);
    }
}
