package com.skypro.coursework2.model.service;

import com.skypro.coursework2.model.exceptions.IncorrectCallGetRandomQuestionBCQuestionServiceEmpty;
import com.skypro.coursework2.model.unit.Question;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Random;

@Service
public class JavaQuestionService implements QuestionService {
    List<Question> questionPull = new ArrayList<Question>();

    @Override
    public boolean add(String question, String answer) {
        boolean questionExists = false;
        for (Question value : questionPull) {
            if (value.getQuestion().equals(question)) {
                if (value.getAnswer().equals(answer)) {
                    questionExists = true;
                    break;
                }
            }
        }
        if (!questionExists) {
            questionPull.add(new Question(question, answer));
            return true;
        } else {
            return false;
        }
    }

    @Override
    public boolean add(Question question) {
        boolean questionExists = false;
        for (Question value : questionPull) {
            if (value.getQuestion().equals(question.getQuestion())) {
                if (value.getAnswer().equals(question.getAnswer())) {
                    questionExists = true;
                    break;
                }
            }
        }
        if (!questionExists) {
            questionPull.add(question);
            return true;
        } else {
            return false;
        }
    }

    @Override
    public boolean remove(Question question) {
        boolean removeSuccses = false;
        for (int i = 0; i < questionPull.size(); i++) {
            if (questionPull.get(i).getQuestion().equals(question.getQuestion())) {
                questionPull.remove(i);
                removeSuccses = true;
            }
        }
        return removeSuccses;
    }

    @Override
    public Collection<Question> getAll() {
        return questionPull;
    }

    @Override
    public Question getRandomQuestion() {
        if (questionPull.isEmpty()) {
            throw new IncorrectCallGetRandomQuestionBCQuestionServiceEmpty();
        }
        Random random = new Random();
        int randomNumber = random.nextInt(questionPull.size());
        return questionPull.get(randomNumber);
    }
}
