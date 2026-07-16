package com.example.demo.controller;

import com.example.demo.entity.LeaveType;
import com.example.demo.service.LeaveTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpSession;
import java.util.*;

@Controller
@RequestMapping("/leaveType")
public class LeaveTypeController {
    @Autowired private LeaveTypeService service;

    @GetMapping("/list")
    public String list(HttpSession session, Model model) {
        if (session.getAttribute("user") == null) return "redirect:/login";
        model.addAttribute("list", service.findAll()); return "leaveType/list";
    }

    @PostMapping("/add") @ResponseBody
    public Map<String,Object> add(@RequestBody LeaveType lt, HttpSession session) {
        Map<String,Object> r=new HashMap<>();
        if (session.getAttribute("user")==null){r.put("success",false);return r;}
        r.put("success",service.add(lt)); return r;
    }

    @PostMapping("/update") @ResponseBody
    public Map<String,Object> update(@RequestBody LeaveType lt, HttpSession session) {
        Map<String,Object> r=new HashMap<>();
        if (session.getAttribute("user")==null){r.put("success",false);return r;}
        r.put("success",service.update(lt)); return r;
    }

    @PostMapping("/delete") @ResponseBody
    public Map<String,Object> delete(@RequestParam Integer id, HttpSession session) {
        Map<String,Object> r=new HashMap<>();
        if (session.getAttribute("user")==null){r.put("success",false);return r;}
        r.put("success",service.delete(id)); return r;
    }
}
