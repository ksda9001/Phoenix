package com.phoenix.service.impl;

import com.phoenix.mapper.UserMemberMapper;
import com.phoenix.service.UserMemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserMemberServiceImpl implements UserMemberService {
    @Autowired
    UserMemberMapper userMemberMapper;
}
