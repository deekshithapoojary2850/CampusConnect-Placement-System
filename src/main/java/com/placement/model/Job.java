package com.placement.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
@Entity @Table(name="job")
public class Job {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank private String companyName;
 @NotBlank private String title;
 @Column(length=2000) private String description;
 @NotBlank private String location;
 private Double salaryLpa;
 @DecimalMin("0.0") @DecimalMax("10.0") private Double minimumCgpa;
 private String eligibleDepartments;
 private LocalDate lastDate;
 private boolean active=true;
 public Job(){}
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getCompanyName(){return companyName;} public void setCompanyName(String v){companyName=v;}
 public String getTitle(){return title;} public void setTitle(String v){title=v;}
 public String getDescription(){return description;} public void setDescription(String v){description=v;}
 public String getLocation(){return location;} public void setLocation(String v){location=v;}
 public Double getSalaryLpa(){return salaryLpa;} public void setSalaryLpa(Double v){salaryLpa=v;}
 public Double getMinimumCgpa(){return minimumCgpa;} public void setMinimumCgpa(Double v){minimumCgpa=v;}
 public String getEligibleDepartments(){return eligibleDepartments;} public void setEligibleDepartments(String v){eligibleDepartments=v;}
 public LocalDate getLastDate(){return lastDate;} public void setLastDate(LocalDate v){lastDate=v;}
 public boolean isActive(){return active;} public void setActive(boolean v){active=v;}
}
