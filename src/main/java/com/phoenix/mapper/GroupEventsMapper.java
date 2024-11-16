package com.phoenix.mapper;

import com.phoenix.entity.GroupEvents;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface GroupEventsMapper {
    GroupEvents selectSignsByID(Integer eventsID, Integer groupID);

    Boolean groupSign(Integer eventsID, Integer groupID);

    Boolean groupUnSign(Integer eventsID, Integer groupID);
}
