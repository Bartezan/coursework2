package com.skypro.coursework2.model.service;

import com.skypro.coursework2.model.exceptions.IncorrectCallGetRandomQuestionBCQuestionServiceEmpty;
import com.skypro.coursework2.model.repository.JavaQuestionRepository;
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
public class JavaQuestionServiceTest {
    @Mock
    private JavaQuestionRepository javaQuestionRepository;
    @InjectMocks
    private JavaQuestionService javaQuestionService;

    @Test
    public void givenNewQuestions_whenAddQuestion_ThenGetNewQuestion() {
        Mockito.when(javaQuestionRepository.add("Вопрос 1", "Ответ 1")).thenReturn(true);
        assertTrue(javaQuestionService.add("Вопрос 1", "Ответ 1"));
        verify(javaQuestionRepository).add("Вопрос 1", "Ответ 1");
    }

    @Test
    public void given2QuestionsWithAnotherAnswer_whenAddQuestion_ThenGet2NewQuestions() {
        Mockito.when(javaQuestionRepository.add("Вопрос 1", "Ответ 1")).thenReturn(true);
        Mockito.when(javaQuestionRepository.add("Вопрос 1", "Ответ 2")).thenReturn(true);
        assertTrue(javaQuestionService.add("Вопрос 1", "Ответ 1"));
        assertTrue(javaQuestionService.add("Вопрос 1", "Ответ 2"));
        verify(javaQuestionRepository).add("Вопрос 1", "Ответ 1");
        verify(javaQuestionRepository).add("Вопрос 1", "Ответ 2");
    }

    @Test
    public void given2EqualsQuestions_whenAddQuestion_ThenGet1NewQuestionsAndFalseReturnInSecond() {
        Mockito.when(javaQuestionRepository.add("Вопрос 1", "Ответ 1"))
                .thenReturn(true)
                .thenReturn(false);
        assertTrue(javaQuestionService.add("Вопрос 1", "Ответ 1"));
        assertFalse(javaQuestionService.add("Вопрос 1", "Ответ 1"));
        verify(javaQuestionRepository, Mockito.times(2)).add("Вопрос 1", "Ответ 1");
    }

    @Test
    public void given1Question_whenRemove_ThenReturnTrue() {
        Question testQuestion = new Question("Вопрос 1", "Ответ 1");
        Mockito.when(javaQuestionRepository.remove(testQuestion)).thenReturn(true);
        assertTrue(javaQuestionService.remove(testQuestion));
        verify(javaQuestionRepository).remove(testQuestion);

    }

    @Test
    public void given1Question_whenRemoveAnother_ThenReturnFalse() {
        Question testQuestion = new Question("Вопрос 1", "Ответ 1");
        Mockito.when(javaQuestionRepository.remove(testQuestion)).thenReturn(false);
        assertFalse(javaQuestionService.remove(testQuestion));
        verify(javaQuestionRepository).remove(testQuestion);
    }

    @Test
    public void given1Question_whenGetAll_ThenReturn1Question() {
        Question testQuestion = new Question("Вопрос 1", "Ответ 1");
        Collection<Question> testCollection = new ArrayList<>() ;
        testCollection.add(testQuestion);
        Mockito.when(javaQuestionRepository.getAll()).thenReturn(testCollection);
        Collection<Question> resultCollection = javaQuestionService.getAll();
        assertFalse(resultCollection.isEmpty());
        assertTrue(resultCollection.contains(testQuestion));
    }

    @Test
    public void givenEmptyQuestionService_whenGetAll_ThenReturnEmptyCollections() {
        Collection<Question> testCollection = javaQuestionService.getAll();
        assertTrue(testCollection.isEmpty());
    }

    @Test
    public void givenEmptyQuestionService_whenGetRandomQuestions_ThenThrowException() {
        IncorrectCallGetRandomQuestionBCQuestionServiceEmpty exxeption = Assertions.assertThrows(IncorrectCallGetRandomQuestionBCQuestionServiceEmpty.class,
                () -> javaQuestionService.getRandomQuestion());
    }

    @Test
    public void givenNotEmptyQuestionService_whenGetRandomQuestions_ThenReturnQuestion() {
        Question testQuestion = new Question("Вопрос 1", "Ответ 1");
        Collection<Question> testCollection = new ArrayList<>() ;
        testCollection.add(testQuestion);
        Mockito.when(javaQuestionRepository.getAll()).thenReturn(testCollection);
        Mockito.when(javaQuestionRepository.getQuestion(0)).thenReturn(testQuestion);
        Question resultQuestion = javaQuestionService.getRandomQuestion();
        assertFalse(resultQuestion.getQuestion().isEmpty());
        assertEquals("Вопрос 1", resultQuestion.getQuestion());
    }
}
