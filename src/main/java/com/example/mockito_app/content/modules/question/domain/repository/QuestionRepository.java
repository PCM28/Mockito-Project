package com.example.mockito_app.content.modules.question.domain.repository;

import java.util.List;

public interface QuestionRepository {
    List<String> findQuestionsByExamId(Long examId);
    void saveQuestion(List<String> questions);
}
