package com.phoenix.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GroupChampionship  implements Serializable {
    //使用宽表设计
    private Integer userID;
    private Integer ID;
    private String groupName;
    private String teamLeaderName;
    private String teamLeaderPhone;
    private String coachName;
    private String coachPhone;
    //运动员1
    private String athleteName;
    private String athleteSex;
    private String athleteAge;
    private String athleteIDCard;
    //运动员2
    private String athleteName2;
    private String athleteSex2;
    private String athleteAge2;
    private String athleteIDCard2;
    //运动员3
    private String athleteName3;
    private String athleteSex3;
    private String athleteAge3;
    private String athleteIDCard3;
    //运动员4
    private String athleteName4;
    private String athleteSex4;
    private String athleteAge4;
    private String athleteIDCard4;
    //运动员5
    private String athleteName5;
    private String athleteSex5;
    private String athleteAge5;
    private String athleteIDCard5;
    //运动员6
    private String athleteName6;
    private String athleteSex6;
    private String athleteAge6;
    private String athleteIDCard6;
    //运动员7
    private String athleteName7;
    private String athleteSex7;
    private String athleteAge7;
    private String athleteIDCard7;
    //运动员8
    private String athleteName8;
    private String athleteSex8;
    private String athleteAge8;
    private String athleteIDCard8;
    //运动员9
    private String athleteName9;
    private String athleteSex9;
    private String athleteAge9;
    private String athleteIDCard9;
    //运动员10
    private String athleteName10;
    private String athleteSex10;
    private String athleteAge10;
    private String athleteIDCard10;
    //替补1
    private String substituteName;
    private String substituteSex;
    private String substituteAge;
    private String substituteIDCard;
    //替补2
    private String substituteName2;
    private String substituteSex2;
    private String substituteAge2;
    private String substituteIDCard2;
    //替补3
    private String substituteName3;
    private String substituteSex3;
    private String substituteAge3;
    private String substituteIDCard3;
    //替补4
    private String substituteName4;
    private String substituteSex4;
    private String substituteAge4;
    private String substituteIDCard4;
}
