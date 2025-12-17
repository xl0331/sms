package com.qinshi111.studentmanagesystem.entity.vo;

import lombok.Data;

import java.util.List;
@Data
public class QuerySelectorVo {
    private List<String> sem;
    private List<String> cname;
    private List<String> classno;
}
