package com.phoenix.mapper;

import com.phoenix.entity.MemberEvents;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface MemberEventsMapper {
    List<Integer> selectSignsByID(List<Integer> infoID);

    Boolean memberSign(Integer eventsID, Integer infoID);

    Boolean memberUnSign(Integer eventsID, Integer infoID);

    List<Integer> selectMemberEventsByID(Integer eventsID);

}
