package com.skypro.coursework2.model.repository;

import com.skypro.coursework2.model.unit.Question;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collection;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(MockitoExtension.class)
public class MathQuestionRepositoryTest {
    private final MathQuestionRepository mathQuestionRepository = new MathQuestionRepository();

    @Test
    public void givenNewQuestions_whenAddQuestion_ThenGetNewQuestion() {
        mathQuestionRepository.add("Вопрос 1", "Ответ 1");
        assertEquals("Вопрос 1", mathQuestionRepository.getQuestion(0).getQuestion());
    }

    @Test
    public void given2QuestionsWithAnotherAnswer_whenAddQuestion_ThenGet2NewQuestions() {
        mathQuestionRepository.add("Вопрос 1", "Ответ 1");
        mathQuestionRepository.add("Вопрос 1", "Ответ 2");
        assertEquals(mathQuestionRepository.getQuestion(0).getQuestion(), mathQuestionRepository.getQuestion(1).getQuestion());
        assertEquals("Ответ 1", mathQuestionRepository.getQuestion(0).getAnswer());
        assertEquals("Ответ 2", mathQuestionRepository.getQuestion(1).getAnswer());
    }

    @Test
    public void given2EqualsQuestions_whenAddQuestion_ThenGet1NewQuestionsAndFalseReturnInSecond() {
        mathQuestionRepository.add("Вопрос 1", "Ответ 1");
        assertEquals("Вопрос 1", mathQuestionRepository.getQuestion(0).getQuestion());
        assertFalse(mathQuestionRepository.add("Вопрос 1", "Ответ 1"));
    }

    @Test
    public void given1Question_whenRemove_ThenReturnTrueAndEmptyList() {
        Question testQuestion = new Question("Вопрос 1", "Ответ 1");
        mathQuestionRepository.add("Вопрос 1", "Ответ 1");
        assertTrue(mathQuestionRepository.remove(testQuestion));
        assertTrue(mathQuestionRepository.getAll().isEmpty());
    }

    @Test
    public void given1Question_whenRemoveAnother_ThenReturnFalse() {
        Question testQuestion = new Question("Вопрос 1", "Ответ 1");
        mathQuestionRepository.add("Вопрос 1", "Ответ 1");
        assertFalse(mathQuestionRepository.remove(new Question(" ", " ")));
        assertFalse(mathQuestionRepository.getAll().isEmpty());
    }

    @Test
    public void given1Question_whenGetAll_ThenReturn1Question() {
        Question testQuestion = new Question("Вопрос 1", "Ответ 1");
        mathQuestionRepository.add("Вопрос 1", "Ответ 1");
        Collection<Question> testCollection = mathQuestionRepository.getAll();
        assertFalse(testCollection.isEmpty());
        assertTrue(testCollection.contains(mathQuestionRepository.getQuestion(0)));
    }

    @Test
    public void givenEmptyQuestionService_whenGetAll_ThenReturnEmptyCollections() {
        Collection<Question> testCollection = mathQuestionRepository.getAll();
        assertTrue(testCollection.isEmpty());
    }
}
