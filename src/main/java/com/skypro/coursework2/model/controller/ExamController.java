package com.skypro.coursework2.model.controller;

import com.skypro.coursework2.model.service.ExaminerServiceImpl;
import com.skypro.coursework2.model.unit.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

@RestController
public class ExamController {
    @Autowired
    private ExaminerServiceImpl examinerService;

    @GetMapping("/exam/get/{amount}")
    public Collection<Question> javaExam(@PathVariable("amount") int amount) {
        return examinerService.getQuestion(amount);
    }
}
