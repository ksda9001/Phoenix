package com.phoenix.mapper;

import com.phoenix.entity.MemberEvents;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface MemberEventsMapper {
    MemberEvents selectSignsByID(Integer eventsID, Integer infoID);

    Boolean memberSign(Integer eventsID, Integer infoID);

    Boolean memberUnSign(Integer eventsID, Integer infoID);

}
