package com.phoenix.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GroupEvents  implements Serializable {
    private Integer ID;
    private Integer eventsID;
    private Integer groupID;
}
