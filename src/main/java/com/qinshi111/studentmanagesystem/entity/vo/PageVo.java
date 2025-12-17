package com.qinshi111.studentmanagesystem.entity.vo;

import lombok.Data;

import java.util.List;
@Data
public class PageVo {
    private List<StudentVo> studentVoList;
    private int total;
}
