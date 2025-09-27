package com.skypro.coursework2.model.repository;

import com.skypro.coursework2.model.unit.Question;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collection;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class JavaQuestionRepositoryTest {
    private final JavaQuestionRepository javaQuestionRepository = new JavaQuestionRepository();

    @Test
    public void givenNewQuestions_whenAddQuestion_ThenGetNewQuestion() {
        javaQuestionRepository.add("Вопрос 1", "Ответ 1");
        assertEquals("Вопрос 1", javaQuestionRepository.getQuestion(0).getQuestion());
    }

    @Test
    public void given2QuestionsWithAnotherAnswer_whenAddQuestion_ThenGet2NewQuestions() {
        javaQuestionRepository.add("Вопрос 1", "Ответ 1");
        javaQuestionRepository.add("Вопрос 1", "Ответ 2");
        assertEquals(javaQuestionRepository.getQuestion(0).getQuestion(), javaQuestionRepository.getQuestion(1).getQuestion());
        assertEquals("Ответ 1", javaQuestionRepository.getQuestion(0).getAnswer());
        assertEquals("Ответ 2", javaQuestionRepository.getQuestion(1).getAnswer());
    }

    @Test
    public void given2EqualsQuestions_whenAddQuestion_ThenGet1NewQuestionsAndFalseReturnInSecond() {
        javaQuestionRepository.add("Вопрос 1", "Ответ 1");
        assertEquals("Вопрос 1", javaQuestionRepository.getQuestion(0).getQuestion());
        assertFalse(javaQuestionRepository.add("Вопрос 1", "Ответ 1"));
    }

    @Test
    public void given1Question_whenRemove_ThenReturnTrueAndEmptyList() {
        Question testQuestion = new Question("Вопрос 1", "Ответ 1");
        javaQuestionRepository.add("Вопрос 1", "Ответ 1");
        assertTrue(javaQuestionRepository.remove(testQuestion));
        assertTrue(javaQuestionRepository.getAll().isEmpty());
    }

    @Test
    public void given1Question_whenRemoveAnother_ThenReturnFalse() {
        Question testQuestion = new Question("Вопрос 1", "Ответ 1");
        javaQuestionRepository.add("Вопрос 1", "Ответ 1");
        assertFalse(javaQuestionRepository.remove(new Question(" ", " ")));
        assertFalse(javaQuestionRepository.getAll().isEmpty());
    }

    @Test
    public void given1Question_whenGetAll_ThenReturn1Question() {
        Question testQuestion = new Question("Вопрос 1", "Ответ 1");
        javaQuestionRepository.add("Вопрос 1", "Ответ 1");
        Collection<Question> testCollection = javaQuestionRepository.getAll();
        assertFalse(testCollection.isEmpty());
        assertTrue(testCollection.contains(javaQuestionRepository.getQuestion(0)));
    }

    @Test
    public void givenEmptyQuestionService_whenGetAll_ThenReturnEmptyCollections() {
        Collection<Question> testCollection = javaQuestionRepository.getAll();
        assertTrue(testCollection.isEmpty());
    }

}
