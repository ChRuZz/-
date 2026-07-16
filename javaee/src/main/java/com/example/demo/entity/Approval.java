package com.example.demo.entity;

import java.time.LocalDateTime;

public class Approval {
    private Integer id;
    private Integer leaveId;
    private Integer approverId;
    private String status;
    private String comment;
    private LocalDateTime createTime;
    private String approverName;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getLeaveId() { return leaveId; }
    public void setLeaveId(Integer v) { this.leaveId = v; }
    public Integer getApproverId() { return approverId; }
    public void setApproverId(Integer v) { this.approverId = v; }
    public String getStatus() { return status; }
    public void setStatus(String v) { this.status = v; }
    public String getComment() { return comment; }
    public void setComment(String v) { this.comment = v; }
    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime v) { this.createTime = v; }
    public String getApproverName() { return approverName; }
    public void setApproverName(String v) { this.approverName = v; }
}
