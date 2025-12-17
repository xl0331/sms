package com.qinshi111.studentmanagesystem.entity.po;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@TableName("teacher")
@Data
public class LoginPo {
    String tno;
    String password;
    String tname;
    String avatar;
    Date last_time;
    String ip;
}
