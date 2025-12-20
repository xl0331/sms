package com.qinshi111.studentmanagesystem.controller;

import com.qinshi111.studentmanagesystem.entity.dto.Course;
import com.qinshi111.studentmanagesystem.entity.dto.Student;
import com.qinshi111.studentmanagesystem.entity.po.CoursePo;
import com.qinshi111.studentmanagesystem.entity.po.StudentPo;
import com.qinshi111.studentmanagesystem.service.StudentService;
import com.qinshi111.studentmanagesystem.utils.Result;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @PostMapping("addStudentBySno")
    public Result addStudentBySno(@RequestBody Student student, HttpServletRequest request){
        String token = request.getHeader("Authorization");
        boolean res=studentService.addStuentBySno(student,token);
        return Result.success(res);
    }
    @PostMapping("addStudentsByCno")
    public Result addStudentsByCno(@RequestBody Course course,HttpServletRequest request){
        String token = request.getHeader("Authorization");
        boolean res=studentService.addStudentsByCno(course,token);
        return Result.success(res);
    }
}
