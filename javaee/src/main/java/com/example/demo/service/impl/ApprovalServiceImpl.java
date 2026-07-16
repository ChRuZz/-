package com.example.demo.service.impl;

import com.example.demo.entity.Approval;
import com.example.demo.mapper.ApprovalMapper;
import com.example.demo.service.ApprovalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ApprovalServiceImpl implements ApprovalService {
    @Autowired private ApprovalMapper mapper;
    @Override public List<Approval> findByLeaveId(Integer leaveId) { return mapper.findByLeaveId(leaveId); }
    @Override public boolean deleteByIds(List<Integer> ids) { return mapper.deleteByIds(ids) > 0; }
}
