package com.example.demo.service.impl;
import com.example.demo.entity.EquipmentMaintain;
import com.example.demo.mapper.EquipmentMaintainMapper;
import com.example.demo.service.EquipmentMaintainService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired; import org.springframework.stereotype.Service;
@Service
public class EquipmentMaintainServiceImpl implements EquipmentMaintainService {
    @Autowired private EquipmentMaintainMapper mapper;
    @Override public List<EquipmentMaintain> findAll() { return mapper.findAll(); }
    @Override public boolean add(EquipmentMaintain em) { return mapper.insert(em)>0; }
    @Override public boolean fix(Integer id) { return mapper.updateStatus(id,"fixed")>0; }
    @Override public boolean deleteByIds(List<Integer> ids) { return mapper.deleteByIds(ids)>0; }
}
