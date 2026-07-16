package com.example.demo.mapper;

import com.example.demo.entity.Leave;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface LeaveMapper {
    List<Leave> findByPage(@Param("userId") Integer userId,
                           @Param("status") String status,
                           @Param("offset") int offset,
                           @Param("pageSize") int pageSize);
    int count(@Param("userId") Integer userId, @Param("status") String status);
    Leave findById(Integer id);
    int insert(Leave leave);
    int update(Leave leave);
    int updateStatus(@Param("id") Integer id, @Param("status") String status);
    int deleteByIds(@Param("ids") List<Integer> ids);
}
