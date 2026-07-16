package com.example.demo.controller;

import com.example.demo.entity.Approval;
import com.example.demo.service.ApprovalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/approval")
public class ApprovalController {
    @Autowired private ApprovalService service;

    @GetMapping("/list/{leaveId}") @ResponseBody
    public List<Approval> list(@PathVariable Integer leaveId) {
        return service.findByLeaveId(leaveId);
    }
}
