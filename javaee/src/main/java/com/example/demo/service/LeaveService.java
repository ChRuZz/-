package com.example.demo.service;

import com.example.demo.entity.Leave;
import java.util.List;
import java.util.Map;

public interface LeaveService {
    Map<String, Object> findPage(Integer userId, String status, int pageNum, int pageSize);
    Leave findById(Integer id);
    boolean add(Leave leave);
    boolean update(Leave leave);
    boolean deleteByIds(List<Integer> ids);
    boolean approve(Integer leaveId, Integer approverId, String status, String comment);
}
