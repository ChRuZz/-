package com.example.demo.controller;

import com.example.demo.entity.Leave;
import com.example.demo.entity.User;
import com.example.demo.service.LeaveService;
import com.example.demo.service.LeaveTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpSession;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

@Controller
@RequestMapping("/leave")
public class LeaveController {
    @Autowired private LeaveService leaveService;
    @Autowired private LeaveTypeService leaveTypeService;

    @GetMapping("/list")
    public String list(@RequestParam(defaultValue="") String status,
                       @RequestParam(defaultValue="1") int pageNum,
                       HttpSession session, Model model) {
        User u = (User) session.getAttribute("user"); if (u==null) return "redirect:/login";
        Integer uid = u.getRole().equals("admin") ? null : u.getId();
        Map<String,Object> page = leaveService.findPage(uid, status.isEmpty()?null:status, pageNum, 5);
        model.addAttribute("page", page); model.addAttribute("status", status); return "leave/list";
    }

    @GetMapping("/add")
    public String addPage(HttpSession session, Model model) {
        if (session.getAttribute("user")==null) return "redirect:/login";
        model.addAttribute("types", leaveTypeService.findAll()); return "leave/add";
    }

    @PostMapping("/add") @ResponseBody
    public Map<String,Object> add(@RequestBody Map<String,Object> param, HttpSession session) {
        Map<String,Object> r=new HashMap<>();
        User u = (User) session.getAttribute("user"); if (u==null){r.put("success",false);r.put("msg","请先登录");return r;}
        Leave l = new Leave();
        l.setUserId(u.getId());
        l.setTypeId(Integer.valueOf(param.get("typeId").toString()));
        l.setStartDate(LocalDate.parse(param.get("startDate").toString()));
        l.setEndDate(LocalDate.parse(param.get("endDate").toString()));
        l.setDays((double)ChronoUnit.DAYS.between(l.getStartDate(), l.getEndDate())+1);
        l.setReason((String)param.get("reason"));
        r.put("success", leaveService.add(l)); return r;
    }

    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Integer id, HttpSession session, Model model) {
        if (session.getAttribute("user")==null) return "redirect:/login";
        model.addAttribute("l", leaveService.findById(id));
        model.addAttribute("types", leaveTypeService.findAll()); return "leave/edit";
    }

    @PostMapping("/update") @ResponseBody
    public Map<String,Object> update(@RequestBody Map<String,Object> param) {
        Map<String,Object> r=new HashMap<>();
        Leave l = new Leave();
        l.setId(Integer.valueOf(param.get("id").toString()));
        l.setTypeId(Integer.valueOf(param.get("typeId").toString()));
        l.setStartDate(LocalDate.parse(param.get("startDate").toString()));
        l.setEndDate(LocalDate.parse(param.get("endDate").toString()));
        l.setDays((double)ChronoUnit.DAYS.between(l.getStartDate(), l.getEndDate())+1);
        l.setReason((String)param.get("reason"));
        r.put("success", leaveService.update(l)); return r;
    }

    @PostMapping("/deleteBatch") @ResponseBody
    public Map<String,Object> deleteBatch(@RequestBody Map<String,List<Integer>> param) {
        Map<String,Object> r=new HashMap<>();
        r.put("success", leaveService.deleteByIds(param.get("ids"))); return r;
    }

    @PostMapping("/approve") @ResponseBody
    public Map<String,Object> approve(@RequestBody Map<String,Object> param, HttpSession session) {
        Map<String,Object> r=new HashMap<>();
        User u = (User) session.getAttribute("user"); if (u==null){r.put("success",false);return r;}
        r.put("success", leaveService.approve(
            Integer.valueOf(param.get("leaveId").toString()),
            u.getId(),
            param.get("status").toString(),
            (String)param.get("comment")));
        return r;
    }

    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Integer id, HttpSession session, Model model) {
        if (session.getAttribute("user")==null) return "redirect:/login";
        model.addAttribute("l", leaveService.findById(id)); return "leave/detail";
    }
}
