package com.qinshi111.studentmanagesystem.service;

import com.qinshi111.studentmanagesystem.entity.dto.DCourseDto;
import com.qinshi111.studentmanagesystem.entity.po.CoursePo;

import java.util.List;

public interface CourseService {

    List<CoursePo> getCourses(String token);

    boolean updateCourse(CoursePo coursePo);

    boolean updateCourseExtend(CoursePo coursePo, String token);
    boolean addCourse(CoursePo coursePo);

    boolean addCourseExtend(CoursePo coursePo, String token);


    boolean deleteCourseExtend(DCourseDto dCourseDto, String token);

    boolean deleteCourse(DCourseDto dCourseDto, String token);
}
