package com.example.mockito_app.content.modules.exam.application.impl;

import com.example.mockito_app.content.modules.exam.application.service.ExamService;
import com.example.mockito_app.content.modules.exam.domain.entity.Exam;
import com.example.mockito_app.content.modules.exam.domain.repository.ExamRepository;
import com.example.mockito_app.content.modules.exam.domain.repository.impl.ExamRepositoryImpl;
import com.example.mockito_app.content.modules.question.domain.repository.QuestionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ExamServiceImplTest {

    ExamRepository examRepository;
    ExamService examService;
    QuestionRepository questionRepository;

    @BeforeEach
    void setUp() {
        examRepository = mock(ExamRepositoryImpl.class);
        examService = new ExamServiceImpl(examRepository, questionRepository);
    }

  @Test
  void getExamByName() {
      List<Exam> examList = Arrays.asList(new Exam(5L, "Mats", Collections.emptyList()),new Exam(6L, "Lenguage", Collections.emptyList()),new Exam(7L, "History", Collections.emptyList()));;

      when(examRepository.findAll()).thenReturn(examList);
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

}