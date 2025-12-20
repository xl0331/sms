package com.qinshi111.studentmanagesystem.entity.dto;

import lombok.Data;

import java.util.List;

@Data
public class Student {
    private List<String> sno;
    private String cno;
    private String sem;
}
