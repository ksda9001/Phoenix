package com.phoenix.service;

import com.phoenix.entity.GroupMember;
import com.phoenix.entity.UserMember;
import com.phoenix.entity.Users;

import java.util.List;
import java.util.Map;

public interface GroupMemberService {
    //列表查找
    List<GroupMember> selectNSearch(Map<String, Object> search);
    //添加
    Boolean addGroupMember(GroupMember groupMember);
    //删除
    Boolean deleteGroupMember(Integer groupID);

    Boolean deleteGroupMemberByList(List<String> IDList);
    //修改
    Boolean updateGroupMember(GroupMember groupMember);

    GroupMember selectGroupByID(String groupID);

    List<GroupMember> adminSelectNSearch(Map<String, Object> search);
}
