package com.qinshi111.studentmanagesystem.entity.dto;

import cn.hutool.core.date.DateTime;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

import java.util.Date;

@Data
@JsonPropertyOrder({"tno","password","code","codeKey","ip"})
public class LoginDto {
    private String tno;
    private String password;
    private String code;
    private String codeKey;
    private String ip;
    private Date lastTime;
}
