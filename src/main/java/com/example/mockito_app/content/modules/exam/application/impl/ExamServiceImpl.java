package com.example.mockito_app.content.modules.exam.application.impl;

import com.example.mockito_app.content.modules.exam.application.service.ExamService;
import com.example.mockito_app.content.modules.exam.domain.entity.Exam;
import com.example.mockito_app.content.modules.exam.domain.repository.ExamRepository;
import com.example.mockito_app.content.modules.question.domain.repository.QuestionRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ExamServiceImpl implements ExamService {

    private final ExamRepository examRepository;
    private final QuestionRepository questionRepository;

    @Override
    public Optional<Exam> getExamByName(String name) {
        return examRepository.findAll().stream().filter(exam -> exam.getName().contains(name)).findFirst();
    }

    @Override
    public Exam findExamByNameWithQuestions(String name) {
        Optional<Exam> optionalExam = getExamByName(name);
        Exam exam = null;
        if(optionalExam.isPresent()) {
            exam = optionalExam.get();
            //ist<String> questions = questionRepository.findQuestionsByExamId(exam.getId());
            //exam.setQuestions(questions);
        }
        return exam;
    }

    @Override
    public Exam save(Exam exam) {
        if(!exam.getName().isEmpty()) questionRepository.saveQuestion(exam.getQuestions());
        return examRepository.saveExam(exam);
    }

}
