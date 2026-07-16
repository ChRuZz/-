package com.example.demo.mapper;
import com.example.demo.entity.EquipmentMaintain;
import java.util.List;
public interface EquipmentMaintainMapper {
    List<EquipmentMaintain> findAll();
    int insert(EquipmentMaintain em);
    int updateStatus(Integer id, String status);
    int deleteByIds(List<Integer> ids);
}
