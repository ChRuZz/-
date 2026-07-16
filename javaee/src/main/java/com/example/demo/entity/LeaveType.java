package com.example.demo.entity;

public class LeaveType {
    private Integer id;
    private String name;
    private Integer maxDays;
    private String description;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String v) { this.name = v; }
    public Integer getMaxDays() { return maxDays; }
    public void setMaxDays(Integer v) { this.maxDays = v; }
    public String getDescription() { return description; }
    public void setDescription(String v) { this.description = v; }
}
