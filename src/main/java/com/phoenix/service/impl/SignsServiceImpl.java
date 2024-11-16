package com.phoenix.service.impl;

import com.phoenix.entity.*;
import com.phoenix.mapper.*;
import com.phoenix.service.SignsService;
import com.phoenix.service.UserService;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.subject.Subject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class SignsServiceImpl implements SignsService {
    @Autowired
    EventsMapper eventsMapper;
    @Autowired
    MemberEventsMapper memberEventsMapper;
    @Autowired
    GroupEventsMapper groupEventsMapper;
    @Autowired
    UserService userService;
    @Autowired
    UserMemberMapper userMemberMapper;
    @Autowired
    GroupMemberMapper groupMemberMapper;

    @Override
    public List<Events> selectNSearch(Map<String, Object> search) {
        String type = (String) search.get("type");
        List<Events> list = eventsMapper.selectNSearch(search);
        Subject currentUser = SecurityUtils.getSubject();
        String userName = (String) currentUser.getPrincipal();
        Users user = userService.selectUserByUsername(userName);
        MemberEvents memberEvents;
        GroupEvents groupEvents;
        UserMember userMember;
        GroupMember groupMember;
        if (type.equals("1")) {
            for (Events events: list){
                memberEvents = memberEventsMapper.selectSignsByID(events.getEventsID(),user.getUserID());
                if (memberEvents == null){
                    events.setSignStatus("0");
                }else events.setSignStatus("1");
            }

        } else{
            for (Events events: list){
                groupEvents = groupEventsMapper.selectSignsByID(events.getEventsID(),user.getUserID());
                if (groupEvents == null){
                    events.setSignStatus("0");
                }else events.setSignStatus("1");
            }
        }

        return list;
    }

    @Override
    public Boolean signEvents(Integer eventsID, Integer userID, String type) {
        if (type.equals("团体会员活动报名")) {
            return groupEventsMapper.groupSign(eventsID, userID);
        } else return memberEventsMapper.memberSign(eventsID, userID);
    }

    @Override
    public Boolean unSignEvents(Integer eventsID, Integer userID, String type) {
        if (type.equals("团体会员活动报名")) {
            return groupEventsMapper.groupUnSign(eventsID, userID);
        } else return memberEventsMapper.memberUnSign(eventsID, userID);
    }
}
