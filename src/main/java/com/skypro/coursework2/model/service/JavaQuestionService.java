package com.skypro.coursework2.model.service;

import com.skypro.coursework2.model.exceptions.IncorrectCallGetRandomQuestionBCQuestionServiceEmpty;
import com.skypro.coursework2.model.repository.JavaQuestionRepository;
import com.skypro.coursework2.model.unit.Question;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Random;

@Service
@Qualifier("javaQuestionService")
public class JavaQuestionService implements QuestionService {
    private final JavaQuestionRepository javaQuestionRepository;

    public JavaQuestionService(JavaQuestionRepository javaQuestionRepository) {
        this.javaQuestionRepository = javaQuestionRepository;
    }

    @Override
    public boolean add(String question, String answer) {
        return javaQuestionRepository.add(question, answer);
    }

    @Override
    public boolean remove(Question question) {
        return javaQuestionRepository.remove(question);
    }

    @Override
    public Collection<Question> getAll() {
        return javaQuestionRepository.getAll();
    }

    @Override
    public Question getRandomQuestion() {
        if (javaQuestionRepository.getAll().isEmpty()) {
            throw new IncorrectCallGetRandomQuestionBCQuestionServiceEmpty();
        }
        Random random = new Random();
        int randomNumber = random.nextInt(javaQuestionRepository.getAll().size());
        return javaQuestionRepository.getQuestion(randomNumber);
    }
}
