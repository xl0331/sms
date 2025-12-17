package com.qinshi111.studentmanagesystem.controller;

import cn.hutool.jwt.JWT;
import com.qinshi111.studentmanagesystem.entity.dto.QueryDto;
import com.qinshi111.studentmanagesystem.entity.dto.StudentDto;
import com.qinshi111.studentmanagesystem.entity.po.CoursePo;
import com.qinshi111.studentmanagesystem.entity.po.StudentPo;
import com.qinshi111.studentmanagesystem.entity.vo.PageVo;
import com.qinshi111.studentmanagesystem.entity.vo.QuerySelectorVo;
import com.qinshi111.studentmanagesystem.entity.vo.StudentVo;
import com.qinshi111.studentmanagesystem.service.HomeService;
import com.qinshi111.studentmanagesystem.utils.Result;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/home")
public class HomeController {
    @Autowired
    private HomeService homeService;
    @PostMapping("/getGrades")
    public Result getGrades(@RequestBody QueryDto queryDto,HttpServletRequest request){
        String token = request.getHeader("Authorization");
        JWT jwt = new JWT(token);
        String tno = (String)jwt.getPayload("tno");
        queryDto.setTno(tno);
        System.out.println(queryDto);
        PageVo students = homeService.getGrades(queryDto);
        return Result.success(students);
    }
    @PostMapping("/updateStudent")
    public Result updateStudent(@RequestBody StudentPo studentPo,HttpServletRequest request){
        String token = request.getHeader("Authorization");
        Boolean result=homeService.updateStudent(studentPo,token);
        if(!result)return Result.fail("更新失败");
        return Result.success("更新成功");
    }
    @GetMapping("/getInfo")
    public Result getInfo(HttpServletRequest request){
        String token = request.getHeader("Authorization");
        System.out.println(token);
        QuerySelectorVo info = homeService.getInfo(token);
        return Result.success(info);
    }
}
