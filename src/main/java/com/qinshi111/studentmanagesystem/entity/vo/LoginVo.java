package com.qinshi111.studentmanagesystem.entity.vo;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

@Data
@JsonPropertyOrder({"tname","avatar","tno","token"})
public class LoginVo {
    private String tname;
    private String avatar;
    private String tno;
    private String token;
}
