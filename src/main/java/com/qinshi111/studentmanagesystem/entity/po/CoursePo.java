package com.qinshi111.studentmanagesystem.entity.po;

import lombok.Data;

@Data
public class CoursePo {
    private String cno;
    private String cname;
    private String cscore;
    private String sem;
    private String classroom;
    private String classTime;
    private int capacity;
    private int enrolled;
    private String status;
}
