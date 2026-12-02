package com.placement.model;

import jakarta.persistence.*;

@Entity
public class Interview {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String interviewDate;
    private String interviewTime;
    private String mode;
    private String result = "Scheduled";
    @ManyToOne
    private InternshipApplication application;

    public Interview() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getInterviewDate() { return interviewDate; }
    public void setInterviewDate(String interviewDate) { this.interviewDate = interviewDate; }
    public String getInterviewTime() { return interviewTime; }
    public void setInterviewTime(String interviewTime) { this.interviewTime = interviewTime; }
    public String getMode() { return mode; }
    public void setMode(String mode) { this.mode = mode; }
    public String getResult() { return result; }
    public void setResult(String result) { this.result = result; }
    public InternshipApplication getApplication() { return application; }
    public void setApplication(InternshipApplication application) { this.application = application; }
}
