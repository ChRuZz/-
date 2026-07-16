package com.example.demo.controller;
import com.example.demo.entity.EquipmentMaintain;
import com.example.demo.service.EquipmentMaintainService;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired; import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpSession;
@Controller @RequestMapping("/equipment")
public class EquipmentMaintainController {
    @Autowired private EquipmentMaintainService service;
    @GetMapping("/list") public String list(HttpSession session, Model model) {
        if(session.getAttribute("user")==null) return "redirect:/login";
        model.addAttribute("list",service.findAll()); return "equipment/list";
    }
    @PostMapping("/add") @ResponseBody public Map<String,Object> add(@RequestBody EquipmentMaintain em) {
        Map<String,Object> r=new HashMap<>(); r.put("success",service.add(em)); return r;
    }
    @PostMapping("/fix") @ResponseBody public Map<String,Object> fix(@RequestParam Integer id) {
        Map<String,Object> r=new HashMap<>(); r.put("success",service.fix(id)); return r;
    }
    @PostMapping("/deleteBatch") @ResponseBody public Map<String,Object> deleteBatch(@RequestBody Map<String,List<Integer>> p) {
        Map<String,Object> r=new HashMap<>(); r.put("success",service.deleteByIds(p.get("ids"))); return r;
    }
}
