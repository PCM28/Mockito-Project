package com.example.mockito_app.content.modules.exam.application.impl;

import com.example.mockito_app.content.modules.exam.application.service.ExamService;
import com.example.mockito_app.content.modules.exam.domain.entity.Exam;
import com.example.mockito_app.content.modules.exam.domain.repository.ExamRepository;
import com.example.mockito_app.content.modules.exam.domain.repository.impl.ExamRepositoryImpl;
import com.example.mockito_app.content.modules.question.domain.repository.QuestionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExamServiceImplTest {

    @Mock
    ExamRepository examRepository;
    @Mock
    QuestionRepository questionRepository;
    @InjectMocks
    ExamService examService;

  @Test
  void getExamByName() {

      when(examRepository.findAll()).thenReturn(Datos.exams);
      Optional<Exam> exam = examService.getExamByName("Mats");

      assertTrue(exam.isPresent());
      assertEquals(5L, exam.orElseThrow().getId());
      assertEquals("Mats", exam.get().getName());
  }

    @Test
    void getExamByNameEmptyList() {
        List<Exam> examList = Collections.emptyList();

        when(examRepository.findAll()).thenReturn(examList);
        Optional<Exam> exam = examService.getExamByName("Mats");

        assertFalse(exam.isPresent());
    }

    @Test
    void QuestionsExamTest() {
        when(examRepository.findAll()).thenReturn(Datos.exams);
        when(questionRepository.findQuestionsByExamId(anyLong())).thenReturn(Datos.questions);
        Exam exam = examService.findExamByNameWithQuestions("Historia");
        assertEquals(5, exam.getQuestions().size());
        assertTrue(exam.getQuestions().contains("Integrales"));
    }

    @Test
    void QuestionsExamVerifyTest() {
        when(examRepository.findAll()).thenReturn(Datos.exams);
        when(questionRepository.findQuestionsByExamId(anyLong())).thenReturn(Datos.questions);
        Exam exam = examService.findExamByNameWithQuestions("Historia");
        assertEquals(5, exam.getQuestions().size());
        assertTrue(exam.getQuestions().contains("Integrales"));
        verify(examRepository).findAll();
        verify(questionRepository).findQuestionsByExamId(anyLong());
    }

    @Test
    void EmptyExamVerifyTest() {
        when(examRepository.findAll()).thenReturn(Collections.emptyList());
        when(questionRepository.findQuestionsByExamId(anyLong())).thenReturn(Datos.questions);
        Exam exam = examService.findExamByNameWithQuestions("Historia");
        assertNull(exam);
        verify(examRepository).findAll();
        verify(questionRepository).findQuestionsByExamId(5L);
    }

    @Test
    void saveExamTest() {
      Exam newExam = Datos.exam;
      newExam.setQuestions(Datos.questions);

      when(examRepository.saveExam(any(Exam.class))).thenReturn(Datos.exam);
      Exam exam = examService.save(newExam);
      assertNotNull(exam.getId());
      assertEquals(8L, exam.getId());
      assertSame("Física", exam.getName());

      verify(examRepository).saveExam(any(Exam.class));
      verify(questionRepository).saveQuestion(anyList());
    }

}