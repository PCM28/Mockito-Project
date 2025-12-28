package com.example.mockito_app.content.modules.exam.application.service;

import com.example.mockito_app.content.modules.exam.domain.entity.Exam;

import java.util.Optional;


public interface ExamService {
    Optional<Exam> getExamByName(String name);
    Exam findExamByNameWithQuestions(String name);
    Exam save(Exam exam);
}
