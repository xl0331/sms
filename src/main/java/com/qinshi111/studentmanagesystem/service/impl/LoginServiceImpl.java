package com.qinshi111.studentmanagesystem.service.impl;

import com.qinshi111.studentmanagesystem.entity.dto.LoginDto;
import com.qinshi111.studentmanagesystem.entity.po.LoginPo;
import com.qinshi111.studentmanagesystem.entity.vo.LoginVo;
import com.qinshi111.studentmanagesystem.mapper.LoginMapper;
import com.qinshi111.studentmanagesystem.service.LoginService;
import com.qinshi111.studentmanagesystem.utils.RedisUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import static com.qinshi111.studentmanagesystem.utils.RedisConstants.LOGIN_CODE;

@Service
public class LoginServiceImpl implements LoginService {
    @Autowired
    private RedisUtils redisUtils;

    @Autowired
    private LoginMapper loginMapper;
    @Override
    public LoginVo login(LoginDto loginDto) {
        LoginPo loginPo = loginMapper.login(loginDto);
        loginMapper.updateIpAndTime(loginDto);
        if(loginPo == null)return null;

        String codeKey=loginDto.getCodeKey();
        String sendCode= (String)redisUtils.get(LOGIN_CODE + codeKey);
        String receiveCode= loginDto.getCode();
        if(!sendCode.equals(receiveCode))return null;

        if(!loginPo.getPassword().equals(loginDto.getPassword()))return null;

        LoginVo loginVo=new LoginVo();
        BeanUtils.copyProperties(loginPo,loginVo);
        return loginVo;
    }
}
