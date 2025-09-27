package com.skypro.coursework2.model.service;

import com.skypro.coursework2.model.exceptions.IncorrectNumberOfQuestionsInTicket;
import com.skypro.coursework2.model.unit.Question;
import com.skypro.coursework2.model.unit.QuestionServiceFixture;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class ExaminerServiceImplTest {
    @Mock
    private JavaQuestionService javaQuestionService;
    @Mock
    private MathQuestionService mathQuestionService;
    @InjectMocks
    private ExaminerServiceImpl examinerService;

    @Test
    public void gevenAmountBiggerThenQuestionsCount_whenGetJavaQuestions_ThenThrowException(){
        int amount = 10;
        Mockito.when(javaQuestionService.getAll()).thenReturn(QuestionServiceFixture.getEmptyQuestionService());
        IncorrectNumberOfQuestionsInTicket exception = Assertions.assertThrows(IncorrectNumberOfQuestionsInTicket.class,
                () -> examinerService.getJavaQuestion(amount));
    }

    @Test
    public void givenAmount1And1QuestionsCount_whenGetJavaQuestions_ThenGet1Questions(){
        int amount = 1;
        Mockito.when(javaQuestionService.getAll()).thenReturn(QuestionServiceFixture.get1QuestionInQuestionService());
        Mockito.when(javaQuestionService.getRandomQuestion()).thenReturn(QuestionServiceFixture.get1Question());
        Collection<Question> result = examinerService.getJavaQuestion(amount);
        List<Question> resultList = new ArrayList<>(result);
        assertEquals(1, resultList.size());
        assertEquals("Вопрос 1", resultList.get(0).getQuestion());
    }
    @Test
    public void gevenAmountBiggerThenQuestionsCount_whenGetMathQuestions_ThenThrowException(){
        int amount = 10;
        Mockito.when(mathQuestionService.getAll()).thenReturn(QuestionServiceFixture.getEmptyQuestionService());
        IncorrectNumberOfQuestionsInTicket exception = Assertions.assertThrows(IncorrectNumberOfQuestionsInTicket.class,
                () -> examinerService.getMathQuestion(amount));
    }

    @Test
    public void givenAmount1And1QuestionsCount_whenGetMathQuestions_ThenGet1Questions(){
        int amount = 1;
        Mockito.when(mathQuestionService.getAll()).thenReturn(QuestionServiceFixture.get1QuestionInQuestionService());
        Mockito.when(mathQuestionService.getRandomQuestion()).thenReturn(QuestionServiceFixture.get1Question());
        Collection<Question> result = examinerService.getMathQuestion(amount);
        List<Question> resultList = new ArrayList<>(result);
        assertEquals(1, resultList.size());
        assertEquals("Вопрос 1", resultList.get(0).getQuestion());
    }

}
