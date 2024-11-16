package com.phoenix.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GroupEvents {
    private Integer ID;
    private Integer eventsID;
    private Integer groupID;
}
