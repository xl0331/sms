package com.qinshi111.studentmanagesystem.mapper;

import com.qinshi111.studentmanagesystem.entity.dto.QueryDto;
import com.qinshi111.studentmanagesystem.entity.po.CoursePo;
import com.qinshi111.studentmanagesystem.entity.po.StudentPo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface HomeMapper {
    public List<StudentPo> getStudentsList(QueryDto queryDto);

    List<String> getSem(String tno);
    List<String> getCourses(String tno);
    List<String> getClassno(String tno);

    Boolean updateStudent(StudentPo studentPo,String tno);

    int getTotal(QueryDto queryDto);
}
