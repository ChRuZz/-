package com.example.demo.service.impl;

import com.example.demo.entity.LeaveType;
import com.example.demo.mapper.LeaveTypeMapper;
import com.example.demo.service.LeaveTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LeaveTypeServiceImpl implements LeaveTypeService {
    @Autowired private LeaveTypeMapper mapper;

    @Override public List<LeaveType> findAll() { return mapper.findAll(); }
    @Override public boolean add(LeaveType lt) { return mapper.insert(lt) > 0; }
    @Override public boolean update(LeaveType lt) { return mapper.update(lt) > 0; }
    @Override public boolean delete(Integer id) { return mapper.deleteById(id) > 0; }
}
