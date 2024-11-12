package com.phoenix.service;

import com.phoenix.entity.UserMember;

import java.util.List;
import java.util.Map;

public interface UserMemberService {
    //列表查找
    List<UserMember> selectNSearch(Map<String, Object> search);

    //添加
    Boolean addUserMember(UserMember userMember);

    //删除
    Boolean deleteUserMember(Integer infoID);

    Boolean deleteUserMemberByList(List<String> IDList);

    //修改
    Boolean updateUserMember(UserMember userMember);

    UserMember selectMemberByID(String infoID);

    List<UserMember> adminSelectNSearch(Map<String, Object> search);
}
