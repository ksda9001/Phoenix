package com.phoenix.controller;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.phoenix.entity.Events;
import com.phoenix.entity.GroupChampionship;
import com.phoenix.entity.MemberChampionship;
import com.phoenix.entity.ResponseData;
import com.phoenix.service.GroupChampionshipService;
import com.phoenix.service.MemberChampionshipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/championship")
public class ChampionshipController {
    @Autowired
    GroupChampionshipService groupChampionshipService;
    @Autowired
    MemberChampionshipService memberChampionshipService;

    //单项赛
    @GetMapping("/memberChampionshipList")
    public String memberChampionshipList(Model model, @RequestParam(value = "keywords", defaultValue = "") String keywords, @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum, @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize) {
        //进行分页，提供关键字查询
        //pageSize为分页的行数
        Map<String, Object> search = new HashMap<>();
        search.put("keywords", keywords);
        PageHelper.startPage(pageNum, pageSize);
        List<MemberChampionship> list = memberChampionshipService.selectNSearch(search);
        //使用PageHelper包装数据
        PageInfo<MemberChampionship> pageInfo = new PageInfo<>(list);
        model.addAttribute("result", new ResponseData<>(200, "ok", pageInfo));
        model.addAttribute("keywords", keywords);
        return "events/eventsList";
    }

    @PostMapping("/addMemberChampionship")
    public ResponseData<String> addMemberChampionship(Model model, MemberChampionship memberChampionship){
        Boolean addMemberChampionship = memberChampionshipService.addMemberChampionship(memberChampionship);
        if (addMemberChampionship){
            return new ResponseData<>(200, "上传成功！", null);
        }else {
            return new ResponseData<>(500, "上传失败！", null);
        }
    }

    @DeleteMapping("/deleteMemberChampionship")
    @ResponseBody
    public ResponseData<String> deleteMemberChampionship(@RequestParam String ID) {
        //Some Magic.
        String[] IDS = ID.split(",");
        List<String> IDList = Arrays.asList(IDS);
        Boolean test = memberChampionshipService.memberChampionshipDelete(IDList);
        if (test) {
            return new ResponseData<>(200, "删除成功！", null);
        } else {
            return new ResponseData<>(500, "删除失败！", null);
        }
    }

    @DeleteMapping("/delMC/{submitID}")
    @ResponseBody
    public ResponseData<String> delMC(@PathVariable String ID) {
        Boolean test = memberChampionshipService.memberChampionshipDeleteSingle(ID);
        if (test) {
            return new ResponseData<>(200, "删除成功！", null);
        } else {
            return new ResponseData<>(500, "删除失败！", null);
        }
    }

   //团体赛
    @GetMapping("/groupChampionshipList")
    public String groupChampionshipList(Model model, @RequestParam(value = "keywords", defaultValue = "") String keywords, @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum, @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize) {
        //进行分页，提供关键字查询
        //pageSize为分页的行数
        Map<String, Object> search = new HashMap<>();
        search.put("keywords", keywords);
        PageHelper.startPage(pageNum, pageSize);
        List<GroupChampionship> list = groupChampionshipService.selectNSearch(search);
        //使用PageHelper包装数据
        PageInfo<GroupChampionship> pageInfo = new PageInfo<>(list);
        model.addAttribute("result", new ResponseData<>(200, "ok", pageInfo));
        model.addAttribute("keywords", keywords);
        return "events/eventsList";
    }

    @PostMapping("/addGroupChampionship")
    public ResponseData<String> addMemberChampionship(Model model, GroupChampionship groupChampionship){
        Boolean addMemberChampionship = groupChampionshipService.addGroupChampionship(groupChampionship);
        if (addMemberChampionship){
            return new ResponseData<>(200, "上传成功！", null);
        }else {
            return new ResponseData<>(500, "上传失败！", null);
        }
    }

    @DeleteMapping("/deleteGroupChampionship")
    @ResponseBody
    public ResponseData<String> adminDel(@RequestParam String ID) {
        //Some Magic.
        String[] IDS = ID.split(",");
        List<String> IDList = Arrays.asList(IDS);
        Boolean test = groupChampionshipService.groupChampionshipDelete(IDList);
        if (test) {
            return new ResponseData<>(200, "删除成功！", null);
        } else {
            return new ResponseData<>(500, "删除失败！", null);
        }
    }
    
    @DeleteMapping("/delGC/{submitID}")
    @ResponseBody
    public ResponseData<String> delGC(@PathVariable String ID) {
        Boolean test = groupChampionshipService.groupChampionshipDeleteSingle(ID);
        if (test) {
            return new ResponseData<>(200, "删除成功！", null);
        } else {
            return new ResponseData<>(500, "删除失败！", null);
        }
    }
}
