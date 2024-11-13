package com.phoenix.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserMember implements Serializable {
    private Integer infoID;
    private String userName;
    private String userSex;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate userBirthday;
    private String userEthnicity;
    private String userParty;
    private String userWork;
    private String userPhone;
    private String userBirthPlace;
    private String userResume;
    private String reviewComments;
    private Integer userID;
    private String status;
}
