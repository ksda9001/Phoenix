package com.phoenix.controller;

import org.apache.shiro.authz.annotation.RequiresRoles;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequiresRoles("admin")
@RequestMapping("/events")
public class EventsController {

    @GetMapping("/addEvents")
    public ModelAndView addEvents(){
        ModelAndView mv = new ModelAndView();
        mv.addObject("method", "post");
        mv.setViewName("events/eventsAdd");
        return mv;
    }

    @GetMapping("/addEvents/{eventsID}")
    public ModelAndView eventsEdit(@PathVariable Integer eventsID) {
        ModelAndView mv = new ModelAndView();
        mv.addObject("blog", blogService.findBlogById(blogId));
        mv.addObject("method", "put");
        mv.setViewName("events/eventsAdd");
        return mv;
    }

    @GetMapping("/eventsList")
    public ModelAndView eventsList(@RequestParam(value = "keywords", defaultValue = "") String keywords) {
        Map<String, Object> search = new HashMap<>();
        search.put("keywords", keywords);
        ModelAndView mv = new ModelAndView();
        Map<String, Object> map = new HashMap<>();
        map.put("begin", 0);
        map.put("size", 6);
        mv.setViewName("events/eventsEdit");
        mv.addObject("events", blogCombinationService.findBlogCombinationByCondition(map));
        return mv;
    }
}
