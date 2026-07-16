package com.example.demo.service;
import com.example.demo.entity.EquipmentMaintain;
import java.util.List;
public interface EquipmentMaintainService {
    List<EquipmentMaintain> findAll();
    boolean add(EquipmentMaintain em); boolean fix(Integer id); boolean deleteByIds(List<Integer> ids);
}
