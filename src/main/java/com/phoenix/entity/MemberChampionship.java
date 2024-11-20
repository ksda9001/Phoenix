package com.phoenix.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MemberChampionship implements Serializable {
    //采用宽表设计
    private Integer ID;
    private Integer userID;
    //单打
    private String singlePlayerName;
    private String singlePlayerIDCard;
    private String singlePlayerSex;
    private String singlePlayerAge;
    private String singlePlayerRole;
    //双打
    private String groupPlayerName;
    private String groupPlayerIDCard;
    private String groupPlayerSex;
    private String groupPlayerAge;
    private String groupPlayerRole;
    //双打人员2
    private String groupPlayerName2;
    private String groupPlayerIDCard2;
    private String groupPlayerSex2;
    private String groupPlayerAge2;
    private String groupPlayerRole2;
}
