package com.phoenix.service;

import com.phoenix.entity.EventsSigns;
import com.phoenix.entity.UserMember;
import com.phoenix.entity.Events;

import java.util.List;
import java.util.Map;

public interface EventsService {
    //列表查找
    List<Events> selectNSearch(Map<String, Object> search);

    Boolean addEvents(Events events);

    Boolean updateEvents(Events events);

    Boolean deleteEvents(List<String> IDList);

    Boolean deleteEventsByID(Integer eventsID);

    Events selectEventsByID(Integer eventsID);
}
