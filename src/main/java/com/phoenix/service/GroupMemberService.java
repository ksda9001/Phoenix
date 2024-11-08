package com.phoenix.service;

import com.phoenix.entity.GroupMember;

public interface GroupMemberService {
    Boolean groupMemberAdd(GroupMember groupMember);

    GroupMember selectGroupMemberByName(String orgName);

    Boolean updateGroupMember(String orgName);

    Boolean deleteGroupMember(String orgName);
}
