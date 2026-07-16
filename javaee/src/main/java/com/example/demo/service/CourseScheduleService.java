package com.example.demo.service;
import com.example.demo.entity.CourseSchedule;
import java.util.List;
public interface CourseScheduleService {
    List<CourseSchedule> findAll(); List<CourseSchedule> findByClassroomId(Integer classroomId);
    boolean add(CourseSchedule cs); boolean update(CourseSchedule cs); boolean deleteByIds(List<Integer> ids);
}
