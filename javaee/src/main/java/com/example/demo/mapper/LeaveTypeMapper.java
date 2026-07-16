package com.example.demo.mapper;

import com.example.demo.entity.LeaveType;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface LeaveTypeMapper {
    List<LeaveType> findAll();
    LeaveType findById(Integer id);
    int insert(LeaveType lt);
    int update(LeaveType lt);
    int deleteById(Integer id);
}
