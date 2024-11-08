package com.phoenix.service.impl;

import com.phoenix.mapper.GroupMemberMapper;
import com.phoenix.service.GroupMemberService;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GroupMemberServiceImpl implements GroupMemberService {
    @Autowired
    GroupMemberMapper groupMemberMapper;
}
