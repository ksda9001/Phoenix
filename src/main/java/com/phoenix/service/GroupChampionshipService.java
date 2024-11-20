package com.phoenix.service;

import com.phoenix.entity.GroupChampionship;

import java.util.List;
import java.util.Map;

public interface GroupChampionshipService {
    Boolean addGroupChampionship(GroupChampionship groupChampionship);

    Boolean groupChampionshipDelete(List<String> idList);

    Boolean groupChampionshipDeleteSingle(String id);

    List<GroupChampionship> selectNSearch(Map<String, Object> search);

    List<GroupChampionship> selectNSearchForUser(Map<String, Object> search);

    GroupChampionship getGroupChampionshipByID(Integer ID);

    Boolean updateGroupChampionship(GroupChampionship groupChampionship);
}
