package com.skypro.coursework2.model.controller;

import com.skypro.coursework2.model.service.MathQuestionService;
import com.skypro.coursework2.model.unit.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

@RestController
public class MathQuestionCintroller {
    @Autowired
    private MathQuestionService mathQuestionService;

    @GetMapping("/exam/math/add/{question}/{answer}")
    public String addQuestion(@PathVariable("question") String question, @PathVariable("answer") String answer) {
        boolean addSuccses = mathQuestionService.add(question, answer);
        if (addSuccses) {
            return "*Вопрос добавлен*";
        } else {
            return "*Вопрос уже существует*";
        }
    }

    @GetMapping("/exam/math/remove/{question}/{answer}")
    public String removeQuestion(@PathVariable("question") String question, @PathVariable("answer") String answer) {
        boolean removeSuccses = mathQuestionService.remove(new Question(question, answer));
        if (removeSuccses) {
            return "*Вопрос удалён*";
        } else {
            return "*Вопрос не найден*";
        }

    }

    @GetMapping("/exam/math")
    public Collection<Question> getAllQuestion() {
        return mathQuestionService.getAll();
    }
}
