package com.example.demo.mapper;
import com.example.demo.entity.Classroom;
import java.util.List;
public interface ClassroomMapper {
    List<Classroom> findByPage(String keyword, int offset, int pageSize);
    int count(String keyword);
    Classroom findById(Integer id);
    int insert(Classroom c);
    int update(Classroom c);
    int deleteByIds(List<Integer> ids);
}
