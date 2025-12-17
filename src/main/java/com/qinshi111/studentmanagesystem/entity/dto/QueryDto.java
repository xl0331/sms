package com.qinshi111.studentmanagesystem.entity.dto;

import lombok.Data;

@Data
public class QueryDto {
    private String sem;
    private String cname;
    private String classno;
    private String sno;
    private String sname;
    private String tno;
    private int currentPage;
    private int pageSize;
}
