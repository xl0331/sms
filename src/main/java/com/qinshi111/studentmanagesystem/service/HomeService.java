package com.qinshi111.studentmanagesystem.service;

import com.qinshi111.studentmanagesystem.entity.dto.QueryDto;
import com.qinshi111.studentmanagesystem.entity.po.CoursePo;
import com.qinshi111.studentmanagesystem.entity.po.StudentPo;
import com.qinshi111.studentmanagesystem.entity.vo.PageVo;
import com.qinshi111.studentmanagesystem.entity.vo.QuerySelectorVo;

import java.util.List;

public interface HomeService {
    PageVo getGrades(QueryDto queryDto);

    QuerySelectorVo getInfo(String token);

    Boolean updateStudent(StudentPo studentDto, String token);
    
}
