package com.example.mockito_app.content.modules.exam.domain.repository;

import com.example.mockito_app.content.modules.exam.domain.entity.Exam;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExamRepository {
    Exam saveExam(Exam exam);
    List<Exam> findAll();
}
