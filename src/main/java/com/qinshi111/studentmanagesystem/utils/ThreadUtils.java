package com.qinshi111.studentmanagesystem.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

public class ThreadUtils {
    private static final ThreadLocal<String> threadLocal=new ThreadLocal<>();
    public static void set(String key){
        threadLocal.set(key);
    }
    public static String get(){
        return threadLocal.get();
    }
}
