package com.example.mockito_app.content.modules.exam.application.impl;

import com.example.mockito_app.content.modules.exam.domain.entity.Exam;
import org.aspectj.weaver.patterns.TypePatternQuestions;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Datos {
    public final static List<Exam> exams = Arrays.asList(
            new Exam(5L, "Mats", Collections.emptyList()),
            new Exam(6L, "Lenguaje", Collections.emptyList()),
            new Exam(7L, "Historia", Collections.emptyList())
            );
    public final static List<String> questions = Arrays.asList("aritmética", "integrales", "derivadas", "trigonometría", "geometría");
    public final static Exam exam = new Exam(8L, "Física", questions);
}
