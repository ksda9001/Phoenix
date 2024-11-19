package com.phoenix.service.impl;

import com.phoenix.entity.GroupChampionship;
import com.phoenix.mapper.GroupChampionshipMapper;
import com.phoenix.service.GroupChampionshipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class GroupChampionshipServiceImpl implements GroupChampionshipService {
    @Autowired
    GroupChampionshipMapper groupChampionshipMapper;

    @Override
    public Boolean addGroupChampionship(GroupChampionship groupChampionship) {
        return null;
    }

    @Override
    public Boolean groupChampionshipDelete(List<String> idList) {
        return null;
    }

    @Override
    public Boolean groupChampionshipDeleteSingle(String id) {
        return null;
    }

    @Override
    public List<GroupChampionship> selectNSearch(Map<String, Object> search) {
        return List.of();
    }
}
