package com.qinshi111.studentmanagesystem.service.impl;

import cn.hutool.jwt.JWT;
import com.qinshi111.studentmanagesystem.entity.dto.DCourseDto;
import com.qinshi111.studentmanagesystem.entity.po.CoursePo;
import com.qinshi111.studentmanagesystem.mapper.CourseMapper;
import com.qinshi111.studentmanagesystem.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {
    @Autowired
    private CourseMapper courseMapper;

    @Override
    public List<CoursePo> getCourses(String token) {
        JWT jwt = new JWT(token);
        String tno = (String) jwt.getPayload("tno");
        List<CoursePo> courses = courseMapper.getCourseAll(tno);
        return courses;
    }

    @Override
    public boolean updateCourse(CoursePo coursePo) {
        int n = courseMapper.updateCourse(coursePo);
        if (n == 0) return false;
        return true;
    }

    @Override
    public boolean updateCourseExtend(CoursePo coursePo, String token) {
        JWT jwt = new JWT(token);
        String tno = (String) jwt.getPayload("tno");
        int n = courseMapper.updateCourseExtend(coursePo,tno);
        if (n == 0) return false;
        return true;
    }

    public boolean addCourse(CoursePo coursePo) {
        int n = courseMapper.addCourse(coursePo);
        if (n == 0) return false;
        return true;
    }

    @Override
    public boolean addCourseExtend(CoursePo coursePo, String token) {
        JWT jwt = new JWT(token);
        String tno = (String) jwt.getPayload("tno");
        int n = courseMapper.addCourseExtend(coursePo,tno);
        if (n == 0) return false;
        return true;
    }

    @Override
    public boolean deleteCourseExtend(DCourseDto dCourseDto, String token) {
        JWT jwt = new JWT(token);
        String tno = (String) jwt.getPayload("tno");
        int n=courseMapper.deleteCourseExtend(dCourseDto, tno);
        if (n == 0) return false;
        return true;
    }

    @Override
    public boolean deleteCourse(DCourseDto dCourseDto, String token) {
        JWT jwt = new JWT(token);
        String tno = (String) jwt.getPayload("tno");
        int n=courseMapper.deleteCourse(dCourseDto, tno);
        if (n == 0) return false;
        return true;
    }
}
