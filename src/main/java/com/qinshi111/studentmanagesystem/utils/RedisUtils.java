package com.qinshi111.studentmanagesystem.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

@Component
public class RedisUtils {
    @Autowired
    private RedisTemplate redisTemplate;
    public void set(String key, String value){
        redisTemplate.opsForValue().set(key,value);
    }
    public void setWithExpire(String key, String value, long expireTime){
        redisTemplate.opsForValue().set(key,value,expireTime, TimeUnit.SECONDS);
    }
    public Object get(String key){
        return redisTemplate.opsForValue().get(key);
    }
    public void del(String key){
        redisTemplate.delete(key);
    }
    public boolean exists(String key){
        return redisTemplate.hasKey(key);
    }
}
