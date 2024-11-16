package com.phoenix.controller;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.phoenix.entity.Events;
import com.phoenix.entity.ResponseData;
import com.phoenix.entity.Users;
import com.phoenix.service.SignsService;
import com.phoenix.service.UserService;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authz.annotation.Logical;
import org.apache.shiro.authz.annotation.RequiresRoles;
import org.apache.shiro.subject.Subject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequiresRoles(value = {"admin", "user"}, logical = Logical.OR)
@RequestMapping("/sign")
public class SignController {

    @Autowired
    SignsService signService;

    @Autowired
    UserService userService;

    @GetMapping("/signList")
    public String signList(Model model, String signType, @RequestParam(value = "keywords", defaultValue = "") String keywords, @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum, @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize) {
        //进行分页，提供关键字查询
        //pageSize为分页的行数
        Map<String, Object> search = new HashMap<>();
        search.put("keywords", keywords);
        PageHelper.startPage(pageNum, pageSize);
        List<Events> list;
        if (signType.equals("group")) {
            model.addAttribute("signsTitle", "团体会员活动报名");
            search.put("type", "1");
            list = signService.selectNSearch(search);
            for (Events events : list) {
                if (events.getGroupID() == null) {
                    events.setSignStatus("0");
                }
            }
        } else if (signType.equals("member")) {
            model.addAttribute("signsTitle", "会员活动报名");
            search.put("type", "2");
            list = signService.selectNSearch(search);
            for (Events events : list) {
                if (events.getInfoID() == null) {
                    events.setSignStatus("0");
                }
            }
        } else {
            list = new ArrayList<>();
        }

        //使用PageHelper包装数据
        PageInfo<Events> pageInfo = new PageInfo<>(list);
        model.addAttribute("result", new ResponseData<>(200, "ok", pageInfo));
        model.addAttribute("keywords", keywords);
        return "/signs/signsListForMembers";
    }

    @DeleteMapping("/unsign")
    @ResponseBody
    public ResponseData<String> unsign(Model model, @RequestParam Integer eventsID, @RequestParam String type) {
        Subject currentUser = SecurityUtils.getSubject();
        String userName = (String) currentUser.getPrincipal();
        Users user = userService.selectUserByUsername(userName);
        if (signService.unSignEvents(eventsID, user.getUserID(), type)) {
            return new ResponseData<>(200, "取消报名成功！", null);
        } else {
            return new ResponseData<>(500, "取消报名失败！", null);
        }
    }

    @PostMapping("/sign")
    @ResponseBody
    public ResponseData<String> sign(Model model, @RequestParam Integer eventsID, @RequestParam String type) {
        Subject currentUser = SecurityUtils.getSubject();
        String userName = (String) currentUser.getPrincipal();
        Users user = userService.selectUserByUsername(userName);
        if (signService.signEvents(eventsID, user.getUserID(), type)) {
            return new ResponseData<>(200, "报名成功！", null);
        } else {
            return new ResponseData<>(500, "报名失败！", null);
        }
    }

}
