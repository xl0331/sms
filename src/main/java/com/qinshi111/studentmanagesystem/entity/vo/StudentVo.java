package com.qinshi111.studentmanagesystem.entity.vo;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

@Data
@JsonPropertyOrder({"sno","sname","cname","classno","regularGrades","finalGrade"})
public class StudentVo {
    private String sno;
    private String sname;
    private String cname;
    private String classno;
    private int regularGrades;
    private int finalGrade;
}
