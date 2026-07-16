package com.example.demo.service.impl;

import com.example.demo.entity.Approval;
import com.example.demo.entity.Leave;
import com.example.demo.mapper.ApprovalMapper;
import com.example.demo.mapper.LeaveMapper;
import com.example.demo.service.LeaveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Service
public class LeaveServiceImpl implements LeaveService {
    @Autowired private LeaveMapper leaveMapper;
    @Autowired private ApprovalMapper approvalMapper;

    @Override
    public Map<String, Object> findPage(Integer userId, String status,
                                         int pageNum, int pageSize) {
        int total = leaveMapper.count(userId, status);
        int offset = (pageNum - 1) * pageSize;
        List<Leave> list = leaveMapper.findByPage(userId, status, offset, pageSize);
        Map<String, Object> result = new HashMap<>();
        result.put("total", total);
        result.put("list", list);
        result.put("pageNum", pageNum);
        result.put("pageSize", pageSize);
        result.put("totalPages", Math.max(1, (int) Math.ceil((double) total / pageSize)));
        return result;
    }

    @Override public Leave findById(Integer id) { return leaveMapper.findById(id); }
    @Override public boolean add(Leave leave) { return leaveMapper.insert(leave) > 0; }
    @Override public boolean update(Leave leave) { return leaveMapper.update(leave) > 0; }
    @Override public boolean deleteByIds(List<Integer> ids) { return leaveMapper.deleteByIds(ids) > 0; }

    @Override @Transactional
    public boolean approve(Integer leaveId, Integer approverId,
                           String status, String comment) {
        leaveMapper.updateStatus(leaveId, status);
        Approval a = new Approval();
        a.setLeaveId(leaveId);
        a.setApproverId(approverId);
        a.setStatus(status);
        a.setComment(comment);
        return approvalMapper.insert(a) > 0;
    }
}
