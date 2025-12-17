package com.qinshi111.studentmanagesystem.mapper;

import com.qinshi111.studentmanagesystem.entity.dto.LoginDto;
import com.qinshi111.studentmanagesystem.entity.po.LoginPo;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface LoginMapper {
    public LoginPo login(LoginDto loginDto);

    void updateIpAndTime(LoginDto loginDto);
}
