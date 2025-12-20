package com.qinshi111.studentmanagesystem.mapper;

import com.qinshi111.studentmanagesystem.entity.dto.Course;
import com.qinshi111.studentmanagesystem.entity.dto.Student;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface StudentMapper {

    void addStudentBySno(Student sno, String tno);

    void addStudentsByCno(Course course, String tno);
}
