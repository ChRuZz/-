package com.example.demo.service;

import com.example.demo.entity.LeaveType;
import java.util.List;

public interface LeaveTypeService {
    List<LeaveType> findAll();
    boolean add(LeaveType lt);
    boolean update(LeaveType lt);
    boolean delete(Integer id);
}
