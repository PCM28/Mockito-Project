package com.example.mockito_app.content.modules.exam.domain.repository.impl;

import com.example.mockito_app.content.modules.exam.domain.entity.Exam;
import com.example.mockito_app.content.modules.exam.domain.repository.ExamRepository;

import java.util.Collections;
import java.util.List;

public class ExamRepositoryImpl implements ExamRepository {
  @Override
  public Exam saveExam(Exam exam) {
    return null;
  }

  @Override
  public List<Exam> findAll() {
    return Collections.emptyList();
  }
}
