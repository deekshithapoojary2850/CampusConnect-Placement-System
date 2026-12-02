package com.placement.model;
import jakarta.persistence.*;
import java.time.LocalDate;
@Entity @Table(name="placement_record")
public class PlacementRecord {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @OneToOne(optional=false) @JoinColumn(name="application_id", unique=true) private JobApplication application;
 private String offerRole;
 private Double packageLpa;
 private LocalDate joiningDate;
 private String remarks;
 public PlacementRecord(){}
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public JobApplication getApplication(){return application;} public void setApplication(JobApplication v){application=v;}
 public String getOfferRole(){return offerRole;} public void setOfferRole(String v){offerRole=v;}
 public Double getPackageLpa(){return packageLpa;} public void setPackageLpa(Double v){packageLpa=v;}
 public LocalDate getJoiningDate(){return joiningDate;} public void setJoiningDate(LocalDate v){joiningDate=v;}
 public String getRemarks(){return remarks;} public void setRemarks(String v){remarks=v;}
}
