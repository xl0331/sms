package com.qinshi111.studentmanagesystem.mapper;

import com.qinshi111.studentmanagesystem.entity.dto.DCourseDto;
import com.qinshi111.studentmanagesystem.entity.po.CoursePo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CourseMapper {
    List<CoursePo> getCourseAll(String tno);

    int updateCourse();

    int addCourse(CoursePo coursePo);

    int updateCourse(CoursePo coursePo);

    int updateCourseExtend(CoursePo coursePo,  String tno);

    int addCourseExtend(CoursePo coursePo, String tno);

    int deleteCourseExtend(DCourseDto dCourseDto, String tno);

    int deleteCourse(DCourseDto dCourseDto, String tno);
}
