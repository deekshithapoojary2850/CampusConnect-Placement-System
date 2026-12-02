package com.placement.controller;
import com.placement.model.*; import com.placement.service.*; import jakarta.validation.Valid;
import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api")
public class ApiController {
 private final StudentService students; private final JobService jobs; private final JobApplicationService apps; private final PlacementRecordService records;
 public ApiController(StudentService s,JobService j,JobApplicationService a,PlacementRecordService r){students=s;jobs=j;apps=a;records=r;}
 @GetMapping("/health") public Map<String,String> health(){return Map.of("status","ok","application","Placement Student Module");}
 @PostMapping("/students/register") public Student register(@Valid @RequestBody Student s){return students.register(s);}
 @PostMapping("/students/login") public Student login(@RequestBody Map<String,String> body){return students.login(body.get("email"),body.get("password"));}
 @GetMapping("/students") public List<Student> students(){return students.all();}
 @GetMapping("/students/{id}") public Student student(@PathVariable Long id){return students.get(id);}
 @PutMapping("/students/{id}") public Student update(@PathVariable Long id,@RequestBody Student s){return students.update(id,s);}
 @GetMapping("/jobs") public List<Job> jobs(){return jobs.all();}
 @GetMapping("/jobs/{id}") public Job job(@PathVariable Long id){return jobs.get(id);}
 @PostMapping("/jobs") public Job createJob(@Valid @RequestBody Job j){return jobs.create(j);}
 @GetMapping("/jobs/{jobId}/eligibility/{studentId}") public Map<String,Object> eligibility(@PathVariable Long jobId,@PathVariable Long studentId){Student s=students.get(studentId);Job j=jobs.get(jobId);return Map.of("eligible",jobs.eligible(s,j),"message",jobs.eligible(s,j)?"You are eligible to apply":"You do not meet the eligibility criteria");}
 @PostMapping("/applications") public JobApplication apply(@RequestBody Map<String,Long> b){return apps.apply(b.get("studentId"),b.get("jobId"));}
 @GetMapping("/applications/student/{id}") public List<JobApplication> applications(@PathVariable Long id){return apps.byStudent(id);}
 @GetMapping("/placements") public List<PlacementRecord> placements(){return records.all();}
 @PostMapping("/placements") public PlacementRecord placement(@RequestBody Map<String,String> b){return records.create(Long.valueOf(b.get("applicationId")),b.get("offerRole"),b.get("packageLpa")==null?null:Double.valueOf(b.get("packageLpa")),b.get("joiningDate")==null||b.get("joiningDate").isBlank()?null:java.time.LocalDate.parse(b.get("joiningDate")),b.getOrDefault("remarks",""));}
 @ExceptionHandler({IllegalArgumentException.class,NoSuchElementException.class})
 public ResponseEntity<Map<String,String>> handle(RuntimeException ex){return ResponseEntity.badRequest().body(Map.of("error",ex.getMessage()==null?"Request failed":ex.getMessage()));}
}
