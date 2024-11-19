package com.phoenix.service.impl;

import com.phoenix.entity.MemberChampionship;
import com.phoenix.mapper.MemberChampionshipMapper;
import com.phoenix.service.MemberChampionshipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class MemberChampionshipServiceImpl implements MemberChampionshipService {
    @Autowired
    MemberChampionshipMapper memberChampionshipMapper;

    @Override
    public Boolean addMemberChampionship(MemberChampionship memberChampionship) {
        return null;
    }

    @Override
    public Boolean memberChampionshipDelete(List<String> idList) {
        return null;
    }

    @Override
    public Boolean memberChampionshipDeleteSingle(String id) {
        return null;
    }

    @Override
    public List<MemberChampionship> selectNSearch(Map<String, Object> search) {
        return List.of();
    }
}
