package com.qinshi111.studentmanagesystem.service;

import com.qinshi111.studentmanagesystem.entity.dto.Course;
import com.qinshi111.studentmanagesystem.entity.dto.Student;
import org.apache.ibatis.annotations.Param;

public interface StudentService {
    boolean addStuentBySno(Student student, String token);

    boolean addStudentsByCno(Course course, String token);
}
