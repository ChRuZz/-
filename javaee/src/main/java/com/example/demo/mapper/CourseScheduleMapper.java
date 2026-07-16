package com.example.demo.mapper;
import com.example.demo.entity.CourseSchedule;
import java.util.List;
public interface CourseScheduleMapper {
    List<CourseSchedule> findByClassroomId(Integer classroomId);
    List<CourseSchedule> findAll();
    CourseSchedule findById(Integer id);
    int insert(CourseSchedule cs);
    int update(CourseSchedule cs);
    int deleteByIds(List<Integer> ids);
}
