package com.phoenix.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MemberEvents  implements Serializable {
    private Integer ID;
    private Integer eventsID;
    private Integer infoID;
}
