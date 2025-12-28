package com.example.mockito_app.content.modules.exam.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class Exam {
    private Long id;
    private String name;
    private List<String> questions;


}
