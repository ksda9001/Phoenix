package com.phoenix.mapper;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface GroupChampionshipMapper {
    Boolean addGroupChampionship(GroupChampionship groupChampionship);

    Boolean groupChampionshipDelete(List<String> idList);

    Boolean groupChampionshipDeleteSingle(String id);

    List<GroupChampionship> selectNSearch(Map<String, Object> search);
}
