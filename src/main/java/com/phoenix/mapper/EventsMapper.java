package com.phoenix.mapper;

import com.phoenix.entity.Events;
import com.phoenix.entity.UserMember;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface EventsMapper {
    //列表查找
    List<Events> selectNSearch(Map<String, Object> search);

    Boolean addEvents(Events events);

    Boolean updateEvents(Events events);

    Boolean deleteEventsByID(Integer eventsID);

    Boolean deleteEvents(List<String> IDList);

    Events selectEventsByID(Integer eventsID);
}
