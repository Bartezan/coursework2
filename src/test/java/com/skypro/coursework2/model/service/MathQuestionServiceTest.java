package com.skypro.coursework2.model.service;

import com.skypro.coursework2.model.exceptions.IncorrectCallGetRandomQuestionBCQuestionServiceEmpty;
import com.skypro.coursework2.model.repository.MathQuestionRepository;
import com.skypro.coursework2.model.unit.Question;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Collection;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class MathQuestionServiceTest {
    @Mock
    private MathQuestionRepository mathQuestionRepository;
    @InjectMocks
    private MathQuestionService mathQuestionService;

    @Test
    public void givenNewQuestions_whenAddQuestion_ThenGetNewQuestion() {
        Mockito.when(mathQuestionRepository.add("Вопрос 1", "Ответ 1")).thenReturn(true);
        assertTrue(mathQuestionService.add("Вопрос 1", "Ответ 1"));
        verify(mathQuestionRepository).add("Вопрос 1", "Ответ 1");
    }

    @Test
    public void given2QuestionsWithAnotherAnswer_whenAddQuestion_ThenGet2NewQuestions() {
        Mockito.when(mathQuestionRepository.add("Вопрос 1", "Ответ 1")).thenReturn(true);
        Mockito.when(mathQuestionRepository.add("Вопрос 1", "Ответ 2")).thenReturn(true);
        assertTrue(mathQuestionService.add("Вопрос 1", "Ответ 1"));
        assertTrue(mathQuestionService.add("Вопрос 1", "Ответ 2"));
        verify(mathQuestionRepository).add("Вопрос 1", "Ответ 1");
        verify(mathQuestionRepository).add("Вопрос 1", "Ответ 2");
    }

    @Test
    public void given2EqualsQuestions_whenAddQuestion_ThenGet1NewQuestionsAndFalseReturnInSecond() {
        Mockito.when(mathQuestionRepository.add("Вопрос 1", "Ответ 1"))
                .thenReturn(true)
                .thenReturn(false);
        assertTrue(mathQuestionService.add("Вопрос 1", "Ответ 1"));
        assertFalse(mathQuestionService.add("Вопрос 1", "Ответ 1"));
        verify(mathQuestionRepository, Mockito.times(2)).add("Вопрос 1", "Ответ 1");
    }

    @Test
    public void given1Question_whenRemove_ThenReturnTrue() {
        Question testQuestion = new Question("Вопрос 1", "Ответ 1");
        Mockito.when(mathQuestionRepository.remove(testQuestion)).thenReturn(true);
        assertTrue(mathQuestionService.remove(testQuestion));
        verify(mathQuestionRepository).remove(testQuestion);

    }

    @Test
    public void given1Question_whenRemoveAnother_ThenReturnFalse() {
        Question testQuestion = new Question("Вопрос 1", "Ответ 1");
        Mockito.when(mathQuestionRepository.remove(testQuestion)).thenReturn(false);
        assertFalse(mathQuestionService.remove(testQuestion));
        verify(mathQuestionRepository).remove(testQuestion);
    }

    @Test
    public void given1Question_whenGetAll_ThenReturn1Question() {
        Question testQuestion = new Question("Вопрос 1", "Ответ 1");
        Collection<Question> testCollection = new ArrayList<>();
        testCollection.add(testQuestion);
        Mockito.when(mathQuestionRepository.getAll()).thenReturn(testCollection);
        Collection<Question> resultCollection = mathQuestionService.getAll();
        assertFalse(resultCollection.isEmpty());
        assertTrue(resultCollection.contains(testQuestion));
    }

    @Test
    public void givenEmptyQuestionService_whenGetAll_ThenReturnEmptyCollections() {
        Collection<Question> testCollection = mathQuestionService.getAll();
        assertTrue(testCollection.isEmpty());
    }

    @Test
    public void givenEmptyQuestionService_whenGetRandomQuestions_ThenThrowException() {
        IncorrectCallGetRandomQuestionBCQuestionServiceEmpty exxeption = Assertions.assertThrows(IncorrectCallGetRandomQuestionBCQuestionServiceEmpty.class,
                () -> mathQuestionService.getRandomQuestion());
    }

    @Test
    public void givenNotEmptyQuestionService_whenGetRandomQuestions_ThenReturnQuestion() {
        Question testQuestion = new Question("Вопрос 1", "Ответ 1");
        Collection<Question> testCollection = new ArrayList<>();
        testCollection.add(testQuestion);
        Mockito.when(mathQuestionRepository.getAll()).thenReturn(testCollection);
        Mockito.when(mathQuestionRepository.getQuestion(0)).thenReturn(testQuestion);
        Question resultQuestion = mathQuestionService.getRandomQuestion();
        assertFalse(resultQuestion.getQuestion().isEmpty());
        assertEquals("Вопрос 1", resultQuestion.getQuestion());
    }
}
