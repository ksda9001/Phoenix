package com.phoenix.controller;

import com.phoenix.entity.Users;
import com.phoenix.service.UserService;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.subject.Subject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class CommonController {
    @Autowired
    UserService userService;

    @GetMapping({"/login"})
    public String login() {
        return "control/login";
    }

    @GetMapping("/register")
    public String register() {
        return "control/register";
    }

    @GetMapping("/welcome")
    public String welcome() {
        return "control/welcome";
    }

    @GetMapping("/userWelcome")
    public String userWelcome() {
        return "user/userWelcome";
    }

    @GetMapping("/error")
    public String error() {
        return "error";
    }

    //系统登出
    @RequestMapping("/logout")
    public String logout() {
        //调用Shiro清除token
        SecurityUtils.getSubject().logout();
        return "control/login";
    }

    @GetMapping("/editUser")
    public String editUser(Model model, String userID) {
        Users user = userService.selectUserByID(userID);
        model.addAttribute("user", user);
        return "admin/adminEdit";
    }

    //区分用于权限管理
    @GetMapping("/editSelf")
    public String editSelf(Model model) {
        Subject currentUser = SecurityUtils.getSubject();
        String userName = (String) currentUser.getPrincipal();
        Users user = userService.selectUserByUsername(userName);
        model.addAttribute("user", user);
        return "user/userEdit";
    }

    @GetMapping("/adminAdd")
    public String adminAdd() {
        return "admin/adminAdd";
    }

    @GetMapping("/memberInfo")
    public String memberInfo() {
        return "user/memberInfo";
    }

    @GetMapping("/groupInfo")
    public String groupInfo() {
        return "user/groupInfo";
    }

    @GetMapping("/editMemberInfo")
    public String editMemberInfo() {
        return "user/memberInfoEdit";
    }

    @GetMapping("/editGroupInfo")
    public String editGroupInfo() {
        return "user/groupInfoEdit";
    }
}
