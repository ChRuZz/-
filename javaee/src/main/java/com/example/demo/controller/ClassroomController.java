package com.example.demo.controller;
import com.example.demo.entity.Classroom;
import com.example.demo.service.ClassroomService;
import org.springframework.beans.factory.annotation.Autowired; import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpSession; import java.util.*;
@Controller @RequestMapping("/classroom")
public class ClassroomController {
    @Autowired private ClassroomService service;
    @GetMapping("/list") public String list(@RequestParam(defaultValue="") String kw,
        @RequestParam(defaultValue="1") int pageNum, HttpSession session, Model model) {
        if(session.getAttribute("user")==null) return "redirect:/login";
        model.addAttribute("page",service.findPage(kw.isEmpty()?null:kw,pageNum,5));
        model.addAttribute("kw",kw); return "classroom/list";
    }
    @PostMapping("/add") @ResponseBody public Map<String,Object> add(@RequestBody Classroom c) {
        Map<String,Object> r=new HashMap<>(); r.put("success",service.add(c)); return r;
    }
    @PostMapping("/update") @ResponseBody public Map<String,Object> update(@RequestBody Classroom c) {
        Map<String,Object> r=new HashMap<>(); r.put("success",service.update(c)); return r;
    }
    @PostMapping("/deleteBatch") @ResponseBody public Map<String,Object> deleteBatch(@RequestBody Map<String,List<Integer>> p) {
        Map<String,Object> r=new HashMap<>(); r.put("success",service.deleteByIds(p.get("ids"))); return r;
    }
}
