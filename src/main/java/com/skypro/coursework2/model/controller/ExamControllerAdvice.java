package com.skypro.coursework2.model.controller;

import com.skypro.coursework2.model.errors.ErrorCode;
import com.skypro.coursework2.model.errors.ExamError;
import com.skypro.coursework2.model.exceptions.IncorrectCallGetRandomQuestionBCQuestionServiceEmpty;
import com.skypro.coursework2.model.exceptions.IncorrectNumberOfQuestionsInTicket;
import com.skypro.coursework2.model.exceptions.MethodNotAvailable;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExamControllerAdvice {
    @ExceptionHandler
    public ResponseEntity<ExamError> incorrectNumberOfQuestionsInTicket(IncorrectNumberOfQuestionsInTicket e) {
        ExamError response = new ExamError(ErrorCode.INOQIT, "Запрошенное количество вопросов в билете: " + e.getAmount() + ", больше чем общее количество вопросов: " + e.getCountQuestions());
        return new ResponseEntity<ExamError>(response, HttpStatusCode.valueOf(400));
    }

    @ExceptionHandler(IncorrectCallGetRandomQuestionBCQuestionServiceEmpty.class)
    public ResponseEntity<ExamError> incorrectCallGetRandomQuestionBCQuestionServiceEmpty() {
        ExamError response = new ExamError(ErrorCode.ICGRQBCQSE, "Некорректный вызов getRandomQuestion т.к. QuestionServise пуст");
        return new ResponseEntity<ExamError>(response, HttpStatusCode.valueOf(500));
    }

    @ExceptionHandler(MethodNotAvailable.class)
    public  ResponseEntity<ExamError> methodNotAvailable(){
        ExamError response = new ExamError(ErrorCode.MNA,"Метод не доступен или находится на переработке");
        return new ResponseEntity<ExamError>(response, HttpStatusCode.valueOf(405));
    }
}
