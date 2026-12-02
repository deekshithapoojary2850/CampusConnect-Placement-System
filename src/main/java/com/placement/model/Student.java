package com.placement.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity @Table(name="student")
public class Student {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank private String fullName;
 @Email @NotBlank @Column(unique=true) private String email;
 @NotBlank private String password;
 @NotBlank private String department;
 @DecimalMin("0.0") @DecimalMax("10.0") private Double cgpa;
 private String phone;
 private String skills;
 private String resumeUrl;
 public Student() {}
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getFullName(){return fullName;} public void setFullName(String v){fullName=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getPassword(){return password;} public void setPassword(String v){password=v;}
 public String getDepartment(){return department;} public void setDepartment(String v){department=v;}
 public Double getCgpa(){return cgpa;} public void setCgpa(Double v){cgpa=v;}
 public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
 public String getSkills(){return skills;} public void setSkills(String v){skills=v;}
 public String getResumeUrl(){return resumeUrl;} public void setResumeUrl(String v){resumeUrl=v;}
}
