package com.placement.service;
import com.placement.model.*; import com.placement.repository.*; import org.springframework.stereotype.Service; import java.util.*;
@Service
public class PlacementRecordService {
 private final PlacementRecordRepository records; private final JobApplicationRepository apps;
 public PlacementRecordService(PlacementRecordRepository r,JobApplicationRepository a){records=r;apps=a;}
 public List<PlacementRecord> all(){return records.findAll();}
 public PlacementRecord create(Long applicationId,String role,Double pkg,java.time.LocalDate date,String remarks){
  JobApplication app=apps.findById(applicationId).orElseThrow(()->new NoSuchElementException("Application not found"));
  app.setStatus("SELECTED"); apps.save(app);
  PlacementRecord p=new PlacementRecord();p.setApplication(app);p.setOfferRole(role);p.setPackageLpa(pkg);p.setJoiningDate(date);p.setRemarks(remarks);return records.save(p);
 }
}
