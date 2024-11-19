package com.phoenix.service;

import com.phoenix.entity.MemberChampionship;

import java.util.List;
import java.util.Map;

public interface MemberChampionshipService {
    Boolean addMemberChampionship(MemberChampionship memberChampionship);

    Boolean memberChampionshipDelete(List<String> idList);

    Boolean memberChampionshipDeleteSingle(String id);

    List<MemberChampionship> selectNSearch(Map<String, Object> search);
}
