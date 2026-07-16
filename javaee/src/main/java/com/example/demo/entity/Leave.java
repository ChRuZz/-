package com.example.demo.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Leave {
    private Integer id;
    private Integer userId;
    private Integer typeId;
    private LocalDate startDate;
    private LocalDate endDate;
    private Double days;
    private String reason;
    private String status;
    private LocalDateTime createTime;
    private String username;
    private String typeName;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getUserId() { return userId; }
    public void setUserId(Integer v) { this.userId = v; }
    public Integer getTypeId() { return typeId; }
    public void setTypeId(Integer v) { this.typeId = v; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate v) { this.startDate = v; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate v) { this.endDate = v; }
    public Double getDays() { return days; }
    public void setDays(Double v) { this.days = v; }
    public String getReason() { return reason; }
    public void setReason(String v) { this.reason = v; }
    public String getStatus() { return status; }
    public void setStatus(String v) { this.status = v; }
    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime v) { this.createTime = v; }
    public String getUsername() { return username; }
    public void setUsername(String v) { this.username = v; }
    public String getTypeName() { return typeName; }
    public void setTypeName(String v) { this.typeName = v; }
}
