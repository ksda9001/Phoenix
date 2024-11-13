package com.phoenix.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Events {
    private Integer eventsID;
    private String eventsTitle;
    private String eventsContent;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate eventsSendDate;
}
