package com.example.demo.service.impl;
import com.example.demo.entity.Classroom;
import com.example.demo.mapper.ClassroomMapper;
import com.example.demo.service.ClassroomService;
import org.springframework.beans.factory.annotation.Autowired; import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class ClassroomServiceImpl implements ClassroomService {
    @Autowired private ClassroomMapper mapper;
    @Override public Map<String,Object> findPage(String kw, int pageNum, int pageSize) {
        int total=mapper.count(kw); int offset=(pageNum-1)*pageSize;
        List<Classroom> list=mapper.findByPage(kw,offset,pageSize);
        Map<String,Object> r=new HashMap<>(); r.put("total",total); r.put("list",list);
        r.put("pageNum",pageNum); r.put("totalPages",Math.max(1,(int)Math.ceil((double)total/pageSize))); return r;
    }
    @Override public Classroom findById(Integer id) { return mapper.findById(id); }
    @Override public boolean add(Classroom c) { return mapper.insert(c)>0; }
    @Override public boolean update(Classroom c) { return mapper.update(c)>0; }
    @Override public boolean deleteByIds(List<Integer> ids) { return mapper.deleteByIds(ids)>0; }
}
