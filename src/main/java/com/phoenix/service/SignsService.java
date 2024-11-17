package com.phoenix.service;

import com.phoenix.entity.Events;
import com.phoenix.entity.EventsSigns;

import java.util.List;
import java.util.Map;

public interface SignsService {
    List<Events> selectNSearch(Map<String, Object> search, Integer userID);

    Boolean signEvents(Integer eventsID, Integer userID, String type);

    Boolean unSignEvents(Integer eventsID, Integer userID, String type);

    EventsSigns eventsSigns(Integer eventsID);
}
