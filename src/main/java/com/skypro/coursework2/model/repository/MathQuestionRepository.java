package com.skypro.coursework2.model.repository;

import com.skypro.coursework2.model.unit.Question;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Component
public class MathQuestionRepository implements QuestionRepository {
    private final List<Question> questionList = new ArrayList<>();

    @Override
    public boolean add(String question, String answer) {
        boolean questionExists = false;
        for (Question value : questionList) {
            if (value.getQuestion().equals(question)) {
                if (value.getAnswer().equals(answer)) {
                    questionExists = true;
                    break;
                }
            }
        }
        if (!questionExists) {
            questionList.add(new Question(question, answer));
            return true;
        } else {
            return false;
        }
    }

    @Override
    public boolean remove(Question question) {
        boolean removeSuccses = false;
        for (int i = 0; i < questionList.size(); i++) {
            if (questionList.get(i).getQuestion().equals(question.getQuestion())) {
                if (questionList.get(i).getAnswer().equals(question.getAnswer())) {
                    questionList.remove(i);
                    removeSuccses = true;
                }
            }
        }
        return removeSuccses;
    }

    @Override
    public Collection<Question> getAll() {
        return questionList;
    }

    @Override
    public Question getQuestion(int i) {
        return questionList.get(i);
    }
}
