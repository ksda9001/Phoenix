package com.phoenix.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserMember implements Serializable {
    private Integer infoID;
    private String userName;
    private String userSex;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date userBirthday;
    private String userEthnicity;
    private String userParty;
    private String userWork;
    private String userPhone;
    private String userBirthPlace;
    private String userResume;
    private String reviewComments;
    private Integer userID;
}
