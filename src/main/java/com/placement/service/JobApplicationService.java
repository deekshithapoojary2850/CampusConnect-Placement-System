package com.placement.service;
import com.placement.model.*; import com.placement.repository.*; import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class JobApplicationService {
 private final JobApplicationRepository apps; private final StudentService students; private final JobService jobs;
 public JobApplicationService(JobApplicationRepository a,StudentService s,JobService j){apps=a;students=s;jobs=j;}
 public JobApplication apply(Long studentId,Long jobId){
  Student s=students.get(studentId); Job j=jobs.get(jobId);
  if(!j.isActive()) throw new IllegalArgumentException("This job is closed");
  if(!jobs.eligible(s,j)) throw new IllegalArgumentException("You do not meet this job's eligibility criteria");
  if(apps.existsByStudentIdAndJobId(studentId,jobId)) throw new IllegalArgumentException("You have already applied for this job");
  return apps.save(new JobApplication(){ {setStudent(s);setJob(j);} });
 }
 public List<JobApplication> byStudent(Long id){students.get(id);return apps.findByStudentId(id);}
}
