package com.placement.model;

import jakarta.persistence.*;

@Entity
public class Internship {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String department;
    private String location;
    private String stipend;
    private String deadline;
    private String type;
    @ManyToOne
    private Company company;

    public Internship() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getStipend() { return stipend; }
    public void setStipend(String stipend) { this.stipend = stipend; }
    public String getDeadline() { return deadline; }
    public void setDeadline(String deadline) { this.deadline = deadline; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public Company getCompany() { return company; }
    public void setCompany(Company company) { this.company = company; }
}
