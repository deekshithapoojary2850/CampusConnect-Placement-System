package com.placement.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="job_application", uniqueConstraints=@UniqueConstraint(columnNames={"student_id","job_id"}))
public class JobApplication {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) @JoinColumn(name="student_id") private Student student;
 @ManyToOne(optional=false) @JoinColumn(name="job_id") private Job job;
 private LocalDateTime appliedAt=LocalDateTime.now();
 private String status="APPLIED";
 public JobApplication(){}
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public Student getStudent(){return student;} public void setStudent(Student v){student=v;}
 public Job getJob(){return job;} public void setJob(Job v){job=v;}
 public LocalDateTime getAppliedAt(){return appliedAt;} public void setAppliedAt(LocalDateTime v){appliedAt=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
}
