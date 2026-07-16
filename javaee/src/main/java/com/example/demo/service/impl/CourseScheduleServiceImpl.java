package com.example.demo.service.impl;
import com.example.demo.entity.CourseSchedule;
import com.example.demo.mapper.CourseScheduleMapper;
import com.example.demo.service.CourseScheduleService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired; import org.springframework.stereotype.Service;
@Service
public class CourseScheduleServiceImpl implements CourseScheduleService {
    @Autowired private CourseScheduleMapper mapper;
    @Override public List<CourseSchedule> findAll() { return mapper.findAll(); }
    @Override public List<CourseSchedule> findByClassroomId(Integer cid) { return mapper.findByClassroomId(cid); }
    @Override public boolean add(CourseSchedule cs) { return mapper.insert(cs)>0; }
    @Override public boolean update(CourseSchedule cs) { return mapper.update(cs)>0; }
    @Override public boolean deleteByIds(List<Integer> ids) { return mapper.deleteByIds(ids)>0; }
}
