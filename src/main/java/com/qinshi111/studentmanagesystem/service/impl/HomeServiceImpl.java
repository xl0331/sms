package com.qinshi111.studentmanagesystem.service.impl;

import cn.hutool.jwt.JWT;
import com.qinshi111.studentmanagesystem.entity.dto.QueryDto;
import com.qinshi111.studentmanagesystem.entity.po.StudentPo;
import com.qinshi111.studentmanagesystem.entity.vo.PageVo;
import com.qinshi111.studentmanagesystem.entity.vo.QuerySelectorVo;
import com.qinshi111.studentmanagesystem.entity.vo.StudentVo;
import com.qinshi111.studentmanagesystem.mapper.HomeMapper;
import com.qinshi111.studentmanagesystem.service.HomeService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class HomeServiceImpl implements HomeService {
    @Autowired
    private HomeMapper homeMapper;
    @Override
    public PageVo getGrades(QueryDto queryDto) {
        queryDto.setCurrentPage(queryDto.getCurrentPage()*queryDto.getPageSize());
        List<StudentPo> studentsList = homeMapper.getStudentsList(queryDto);
        int total= homeMapper.getTotal(queryDto);
        System.out.println(studentsList);
        List<StudentVo> studentVoList = new ArrayList<>();
        for (StudentPo studentPo : studentsList) {
            StudentVo studentVo = new StudentVo();
            BeanUtils.copyProperties(studentPo,studentVo);
            studentVoList.add(studentVo);
        }
        PageVo pageVo = new PageVo();
        pageVo.setTotal(total);
        pageVo.setStudentVoList(studentVoList);
        System.out.println(pageVo);
        return pageVo;
    }

    @Override
    public QuerySelectorVo getInfo(String token) {
        QuerySelectorVo querySelectorVo=new QuerySelectorVo();
        JWT jwt=new JWT(token);
        String tno = (String)jwt.getPayload("tno");
        System.out.println("tno="+tno);
        List<String> sem = homeMapper.getSem(tno);
        List<String> course=homeMapper.getCourses(tno);
        List<String> cno=homeMapper.getClassno(tno);
        querySelectorVo.setSem(sem);
        querySelectorVo.setCname(course);
        querySelectorVo.setClassno(cno);
        System.out.println(querySelectorVo);
        return querySelectorVo;
    }

    @Override
    public Boolean updateStudent(StudentPo studentPo, String token) {
        JWT jwt=new JWT(token);
        String tno = (String)jwt.getPayload("tno");
        System.out.println("tno="+tno);
        System.out.println(studentPo);
        Boolean result=homeMapper.updateStudent(studentPo,tno);
        return result;
    }
}
