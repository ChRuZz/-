package com.example.demo.entity;
import java.time.LocalDateTime;
public class EquipmentMaintain {
    private Integer id; private Integer classroomId; private String equipName;
    private String issue; private String status; private LocalDateTime reportTime; private String classroomName;
    public Integer getId() { return id; } public void setId(Integer v) { this.id = v; }
    public Integer getClassroomId() { return classroomId; } public void setClassroomId(Integer v) { this.classroomId = v; }
    public String getEquipName() { return equipName; } public void setEquipName(String v) { this.equipName = v; }
    public String getIssue() { return issue; } public void setIssue(String v) { this.issue = v; }
    public String getStatus() { return status; } public void setStatus(String v) { this.status = v; }
    public LocalDateTime getReportTime() { return reportTime; } public void setReportTime(LocalDateTime v) { this.reportTime = v; }
    public String getClassroomName() { return classroomName; } public void setClassroomName(String v) { this.classroomName = v; }
}
