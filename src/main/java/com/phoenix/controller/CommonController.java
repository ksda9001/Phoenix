package com.phoenix.controller;

import com.phoenix.entity.Users;
import com.phoenix.service.UserService;
import org.apache.shiro.SecurityUtils;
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

//    @RequestMapping({"/","/index"})
//    public String index() {
//        return "index";
//    }

    @GetMapping("/register")
    public String register() {
        return "control/register";
    }

    @GetMapping("/welcome")
    public String welcome() {
        return "control/welcome";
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

    @GetMapping("/adminAdd")
    public String adminAdd() {
        return "admin/adminAdd";
    }
}
