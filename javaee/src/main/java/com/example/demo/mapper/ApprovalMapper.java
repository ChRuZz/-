package com.example.demo.mapper;

import com.example.demo.entity.Approval;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface ApprovalMapper {
    List<Approval> findByLeaveId(Integer leaveId);
    int insert(Approval approval);
    int deleteByIds(@Param("ids") List<Integer> ids);
}
