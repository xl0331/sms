package com.qinshi111.studentmanagesystem.controller;

import com.qinshi111.studentmanagesystem.entity.dto.DCourseDto;
import com.qinshi111.studentmanagesystem.entity.po.CoursePo;
import com.qinshi111.studentmanagesystem.service.CourseService;
import com.qinshi111.studentmanagesystem.utils.Result;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("course")
@Transactional
public class CourseController {
    @Autowired
    private CourseService courseService;
    @GetMapping("/getCourses")
    public Result getCourses(HttpServletRequest request){
        String token = request.getHeader("Authorization");
        List<CoursePo> courses=courseService.getCourses(token);
        return Result.success(courses);
    }
    @PostMapping("/updateCourse")
    public Result updateCourse(@RequestBody CoursePo coursePo,HttpServletRequest request){
        String token = request.getHeader("Authorization");
        boolean result1=courseService.updateCourse(coursePo);
        boolean result2=courseService.updateCourseExtend(coursePo,token);
        if(!(result1&&result2))return Result.fail("update failed");
        return Result.success("update success");
    }
    @PostMapping("addCourse")
    public Result addCourse(@RequestBody CoursePo coursePo,HttpServletRequest request){
        String token = request.getHeader("Authorization");
        boolean result1=courseService.addCourse(coursePo);
        boolean result2=courseService.addCourseExtend(coursePo,token);
        if(!(result1&&result2))return Result.fail("add failed");
        return Result.success("add success");
    }
    @PostMapping("deleteCourse")
    public Result deleteCourse(@RequestBody DCourseDto dCourseDto,HttpServletRequest request){
        String token = request.getHeader("Authorization");
        boolean result2=courseService.deleteCourseExtend(dCourseDto,token);  //删除stc表此课程的关联数据
        boolean result1=courseService.deleteCourse(dCourseDto,token);  //删除tc表此课程与当前教师的关联数据
        if(!(result1&&result2))return Result.fail("delete failed");
        return Result.success("delete success");
    }
}
