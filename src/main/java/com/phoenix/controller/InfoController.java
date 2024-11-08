package com.phoenix.controller;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.phoenix.entity.GroupMember;
import com.phoenix.entity.ResponseData;
import com.phoenix.entity.UserMember;
import com.phoenix.entity.Users;
import com.phoenix.service.GroupMemberService;
import com.phoenix.service.InfoService;
import com.phoenix.service.UserMemberService;
import org.apache.shiro.authz.annotation.RequiresRoles;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequiresRoles(value = {"user"}) //限制非用户输入
@RequestMapping("/info")
public class InfoController {
    @Autowired
    UserMemberService userMemberService;
    @Autowired
    GroupMemberService groupMemberService;

    @PostMapping("/userMemberAdd")
    public String userMemberAdd(Model model, UserMember userMember) {
        Boolean add = userMemberService;
    }

    @PostMapping("/groupMemberAdd")
    public String groupMemberAdd(Model model, GroupMember groupMember) {
        Boolean add = groupMemberService;
    }

    @RequestMapping("/memberList")
    public String memberList(Model model,
                             @RequestParam(value = "keywords", defaultValue = "") String keywords,
                             @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
                             @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize) {
//进行分页，提供关键字查询
        //pageSize为分页的行数
        Map<String, Object> search = new HashMap<>();
        search.put("keywords", keywords);
        PageHelper.startPage(pageNum, pageSize);
        List<Users> list = userMemberService.selectNSearch(search);
        List<Users> list2 = groupMemberService.selectNSearch(search);
        //使用PageHelper包装数据
        PageInfo<Users> pageInfo = new PageInfo<>(list);
        PageInfo<Users> pageInfo2 = new PageInfo<>(list2);
        model.addAttribute("result", new ResponseData<>(200, "ok", pageInfo));
        model.addAttribute("keywords", keywords);
        return "/user/infoEdit";
    }
}
