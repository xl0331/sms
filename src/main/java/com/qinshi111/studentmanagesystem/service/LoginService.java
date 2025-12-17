package com.qinshi111.studentmanagesystem.service;

import com.qinshi111.studentmanagesystem.entity.dto.LoginDto;
import com.qinshi111.studentmanagesystem.entity.vo.LoginVo;

public interface LoginService {
    LoginVo login(LoginDto loginDto);
}
