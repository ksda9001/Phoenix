package com.phoenix.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Events {
    private Integer eventsID;
    private String eventsTitle;
    private String eventsContent;
    @JsonFormat(pattern = "yyyy-MM-dd hh", timezone = "GMT+8")
    private Date eventsSendDate;
    //状态0为保存，1为发布
    private Integer status;
    private Integer infoID;
    private Integer groupID;
    private String signStatus;
}
