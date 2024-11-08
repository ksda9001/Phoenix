package com.phoenix.controller;

import com.phoenix.entity.Users;
import com.phoenix.service.GroupMemberService;
import com.phoenix.service.InfoService;
import com.phoenix.service.UserMemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/info")
public class InfoController {
    @Autowired
    UserMemberService userMemberService;
    @Autowired
    GroupMemberService groupMemberService;

    @GetMapping("/memberInfo")
    public String memberInfo() {

    }


}
