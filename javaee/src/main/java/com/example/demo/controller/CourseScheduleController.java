package com.example.demo.controller;
import com.example.demo.entity.CourseSchedule;
import com.example.demo.service.CourseScheduleService;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired; import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpSession;
@Controller @RequestMapping("/schedule")
public class CourseScheduleController {
    @Autowired private CourseScheduleService service;
    @GetMapping("/list") public String list(HttpSession session, Model model) {
        if(session.getAttribute("user")==null) return "redirect:/login";
        model.addAttribute("list",service.findAll()); return "schedule/list";
    }
    @PostMapping("/add") @ResponseBody public Map<String,Object> add(@RequestBody CourseSchedule cs) {
        Map<String,Object> r=new HashMap<>(); r.put("success",service.add(cs)); return r;
    }
    @PostMapping("/update") @ResponseBody public Map<String,Object> update(@RequestBody CourseSchedule cs) {
        Map<String,Object> r=new HashMap<>(); r.put("success",service.update(cs)); return r;
    }
    @PostMapping("/deleteBatch") @ResponseBody public Map<String,Object> deleteBatch(@RequestBody Map<String,List<Integer>> p) {
        Map<String,Object> r=new HashMap<>(); r.put("success",service.deleteByIds(p.get("ids"))); return r;
    }
}
