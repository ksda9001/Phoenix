package com.phoenix.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GroupMember implements Serializable {
    private Integer groupID;
    private String orgName;
    private String orgLoc;
    private String orgContact;
    private String orgPhone;
    private String orgEmail;
    private String orgMail;
    private String orgResume;
    private String reviewComments;
    private Integer userID;
    private String status;
}
