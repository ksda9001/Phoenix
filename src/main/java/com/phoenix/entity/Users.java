package com.phoenix.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Users implements Serializable {
    private Integer userID;
    private String userName;
    private String password;
    private String userNick;
    private String userhead; //头像
    private String userSex;
    private String userAddress;
    private String userPhone;
    private String userEmail;
    private Date userBirthday;
    private String salt; //加盐
    //安全验证问题
    private String safeQuestion1;
    private String answer1;
    private String safeQuestion2;
    private String answer2;
    //用户权限
    private String role; //权限组
    private String userStatus; //用户状态
}
