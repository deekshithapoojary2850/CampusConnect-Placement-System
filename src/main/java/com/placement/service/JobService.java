package com.placement.service;
import com.placement.model.Job; import com.placement.model.Student; import com.placement.repository.JobRepository;
import org.springframework.stereotype.Service; import java.util.*;
@Service
public class JobService {
 private final JobRepository repo;
 public JobService(JobRepository repo){this.repo=repo;}
 public List<Job> all(){return repo.findByActiveTrue();}
 public Job get(Long id){return repo.findById(id).orElseThrow(()->new NoSuchElementException("Job not found"));}
 public Job create(Job j){return repo.save(j);}
 public boolean eligible(Student s,Job j){
  if(s.getCgpa()==null || j.getMinimumCgpa()!=null && s.getCgpa()<j.getMinimumCgpa()) return false;
  if(j.getEligibleDepartments()!=null && !j.getEligibleDepartments().isBlank())
   return Arrays.stream(j.getEligibleDepartments().split(",")).map(String::trim).anyMatch(d->d.equalsIgnoreCase(s.getDepartment()));
  return true;
 }
}
