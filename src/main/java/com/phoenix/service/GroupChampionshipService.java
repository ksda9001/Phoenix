package com.phoenix.service;

import com.phoenix.entity.GroupChampionship;

import java.util.List;
import java.util.Map;

public interface GroupChampionshipService {
    Boolean addGroupChampionship(GroupChampionship groupChampionship);

    Boolean groupChampionshipDelete(List<String> idList);

    Boolean groupChampionshipDeleteSingle(String id);

    List<GroupChampionship> selectNSearch(Map<String, Object> search);
}
