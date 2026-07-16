package com.example.demo.service;

import com.example.demo.entity.Approval;
import java.util.List;

public interface ApprovalService {
    List<Approval> findByLeaveId(Integer leaveId);
    boolean deleteByIds(List<Integer> ids);
}
