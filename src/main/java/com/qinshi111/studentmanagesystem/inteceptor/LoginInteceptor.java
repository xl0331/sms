package com.qinshi111.studentmanagesystem.inteceptor;

import cn.hutool.json.JSONObject;
import cn.hutool.jwt.JWT;
import cn.hutool.jwt.JWTUtil;
import com.qinshi111.studentmanagesystem.utils.RedisUtils;
import jakarta.annotation.Nullable;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import static com.qinshi111.studentmanagesystem.utils.JwtConstants.JWT_SECRET;
import static com.qinshi111.studentmanagesystem.utils.RedisConstants.LOGIN_TOKEN;

@Component
public class LoginInteceptor implements HandlerInterceptor {
    @Autowired
    private RedisUtils redisUtils;
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String token = request.getHeader("Authorization");
        //System.out.println("interceptor:"+token);
        JWT jwt=JWTUtil.parseToken(token);
        String tno = (String)jwt.getPayload("tno");
        //System.out.println("interceptor:"+tno);
        String redisToken = (String)redisUtils.get(LOGIN_TOKEN + tno);
        //System.out.println("interceptor:"+redisToken);
        if(!redisToken.equals(token))return false;
        //System.out.println(JWTUtil.verify(token,JWT_SECRET.getBytes()));
        if(!JWTUtil.verify(token,JWT_SECRET.getBytes())) throw new Exception("token不合格");
        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable ModelAndView modelAndView) throws Exception {
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable Exception ex) throws Exception {
    }
}
