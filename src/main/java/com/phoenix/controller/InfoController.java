package com.phoenix.controller;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.phoenix.entity.GroupMember;
import com.phoenix.entity.ResponseData;
import com.phoenix.entity.UserMember;
import com.phoenix.entity.Users;
import com.phoenix.service.GroupMemberService;
import com.phoenix.service.UserMemberService;
import com.phoenix.service.UserService;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authz.annotation.RequiresRoles;
import org.apache.shiro.subject.Subject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequiresRoles(value = {"user"})
@RequestMapping("/info")
public class InfoController {
    @Autowired
    UserMemberService userMemberService;
    @Autowired
    GroupMemberService groupMemberService;
    @Autowired
    UserService userService;

    @PostMapping("/userMemberAdd")
    public String userMemberAdd(Model model, UserMember userMember) {
        Subject currentUser = SecurityUtils.getSubject();
        String userName = (String) currentUser.getPrincipal();
        Users user = userService.selectUserByUsername(userName);
        userMember.setUserID(user.getUserID());
        Boolean add = userMemberService.addUserMember(userMember);
        if (add) {
            model.addAttribute("msg", "提交成功，如需修改请前往编辑页面");
        } else {
            model.addAttribute("msg", "提交失败");
        }
        return "user/memberInfo";
    }

    @PostMapping("/groupMemberAdd")
    public String groupMemberAdd(Model model, GroupMember groupMember) {
        Subject currentUser = SecurityUtils.getSubject();
        String userName = (String) currentUser.getPrincipal();
        Users user = userService.selectUserByUsername(userName);
        groupMember.setUserID(user.getUserID());
        Boolean add = groupMemberService.addGroupMember(groupMember);
        if (add) {
            model.addAttribute("msg", "提交成功，如需修改请前往编辑页面");
        } else {
            model.addAttribute("msg", "提交失败");
        }
        return "user/groupInfo";
    }

    @RequestMapping("/userMemberList")
    public String userMemberList(Model model, @RequestParam(value = "keywords", defaultValue = "") String keywords, @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum, @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize) {
//进行分页，提供关键字查询
        //pageSize为分页的行数
        Map<String, Object> search = new HashMap<>();
        search.put("keywords", keywords);
        PageHelper.startPage(pageNum, pageSize);
        Subject currentUser = SecurityUtils.getSubject();
        String userName = (String) currentUser.getPrincipal();
        Users user = userService.selectUserByUsername(userName);
        List<UserMember> list = userMemberService.selectNSearch(search, user.getUserID());
        //使用PageHelper包装数据
        PageInfo<UserMember> pageInfo = new PageInfo<>(list);
        model.addAttribute("result", new ResponseData<>(200, "ok", pageInfo));
        model.addAttribute("keywords", keywords);
        return "/user/memberInfo";
    }

    @RequestMapping("/groupMemberList")
    public String groupMemberList(Model model, @RequestParam(value = "keywords", defaultValue = "") String keywords, @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum, @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize) {
//进行分页，提供关键字查询
        //pageSize为分页的行数
        Map<String, Object> search = new HashMap<>();
        search.put("keywords", keywords);
        PageHelper.startPage(pageNum, pageSize);
        Subject currentUser = SecurityUtils.getSubject();
        Users user = (Users) currentUser.getPrincipal();
        List<GroupMember> list = groupMemberService.selectNSearch(search, user.getUserID());
        //使用PageHelper包装数据
        PageInfo<GroupMember> pageInfo = new PageInfo<>(list);
        model.addAttribute("result", new ResponseData<>(200, "ok", pageInfo));
        model.addAttribute("keywords", keywords);
        return "/user/groupInfo";
    }
}
