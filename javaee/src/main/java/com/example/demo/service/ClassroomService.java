package com.example.demo.service;
import com.example.demo.entity.Classroom;
import java.util.List; import java.util.Map;
public interface ClassroomService {
    Map<String,Object> findPage(String keyword, int pageNum, int pageSize);
    Classroom findById(Integer id);
    boolean add(Classroom c); boolean update(Classroom c); boolean deleteByIds(List<Integer> ids);
}
