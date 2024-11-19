package com.phoenix.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EventsSigns implements Serializable {
    private Integer eventsID;
    private String objectsName;
}
