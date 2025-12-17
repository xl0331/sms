package com.qinshi111.studentmanagesystem.controller;

import cn.hutool.captcha.CaptchaUtil;
import cn.hutool.captcha.LineCaptcha;
import cn.hutool.extra.servlet.JakartaServletUtil;
import cn.hutool.jwt.JWTUtil;
import com.qinshi111.studentmanagesystem.entity.dto.LoginDto;
import com.qinshi111.studentmanagesystem.entity.vo.LoginVo;
import com.qinshi111.studentmanagesystem.service.LoginService;
import com.qinshi111.studentmanagesystem.utils.JwtConstants;
import com.qinshi111.studentmanagesystem.utils.RedisUtils;
import com.qinshi111.studentmanagesystem.utils.Result;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import static com.qinshi111.studentmanagesystem.utils.RedisConstants.LOGIN_CODE;
import static com.qinshi111.studentmanagesystem.utils.RedisConstants.LOGIN_TOKEN;

@RestController
@RequestMapping("/login")
public class LoginController {
    @Autowired
    private RedisUtils redisUtils;

    @Autowired
    private LoginService loginService;

    @GetMapping("/getCode")
    public Result getCode() {
        LineCaptcha lineCaptcha = CaptchaUtil.createLineCaptcha(110, 32);
        String code= lineCaptcha.getCode();
        String codeKey=UUID.randomUUID().toString();
        redisUtils.setWithExpire(LOGIN_CODE+codeKey,code,60*2);
        Map<String,String> result = new HashMap<>();
        result.put("code",lineCaptcha.getImageBase64Data());
        result.put("codeKey",codeKey);
        System.out.println(code);
        return Result.success(result);
    }
    @PostMapping
    public Result login(@Validated @RequestBody LoginDto loginDto, HttpServletRequest httpServletRequest) {
        loginDto.setIp(JakartaServletUtil.getClientIP(httpServletRequest));
        loginDto.setLastTime(new Date());
        System.out.println(loginDto);
        LoginVo loginVo=loginService.login(loginDto);
        if(loginVo==null)return Result.fail("登录失败");
        Map<String, Object> map = new HashMap<String, Object>() {
            private static final long serialVersionUID = 1L;
            {
                put("tname", loginVo.getTname());
                put("tno",loginVo.getTno());
                put("avatar", loginVo.getAvatar());
                put("expire_time", System.currentTimeMillis() + 1000 * 60 * 60 * 24);
            }
        };
        String token = JWTUtil.createToken(map, JwtConstants.JWT_SECRET.getBytes());
        redisUtils.setWithExpire(LOGIN_TOKEN+loginVo.getTno(),token,60*60*24);
        loginVo.setToken(token);
        return Result.success(loginVo);
    }
}
