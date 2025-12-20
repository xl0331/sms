package com.qinshi111.studentmanagesystem.service.impl;

import cn.hutool.jwt.JWT;
import com.qinshi111.studentmanagesystem.entity.dto.Course;
import com.qinshi111.studentmanagesystem.entity.dto.Student;
import com.qinshi111.studentmanagesystem.mapper.StudentMapper;
import com.qinshi111.studentmanagesystem.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentMapper studentMapper;
    @Override
    public boolean addStuentBySno(Student student, String token) {
        JWT jwt=new JWT(token);
        String tno = (String)jwt.getPayload("tno");
        studentMapper.addStudentBySno(student,tno);
        return false;
    }

    @Override
    public boolean addStudentsByCno(Course course, String token) {
        JWT jwt=new JWT(token);
        String tno = (String)jwt.getPayload("tno");
        studentMapper.addStudentsByCno(course,tno);
        return false;
    }

}
