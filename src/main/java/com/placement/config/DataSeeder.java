package com.placement.config;
import com.placement.model.Job; import com.placement.repository.JobRepository;
import org.springframework.boot.CommandLineRunner; import org.springframework.context.annotation.Bean; import org.springframework.context.annotation.Configuration;
import java.time.LocalDate;
@Configuration
public class DataSeeder {
 @Bean CommandLineRunner seed(JobRepository jobs){return args->{
  if(jobs.count()==0){
   Job a=new Job();a.setCompanyName("Infosys");a.setTitle("Graduate Engineer Trainee");a.setDescription("Entry-level software engineering opportunity.");a.setLocation("Bengaluru");a.setSalaryLpa(3.6);a.setMinimumCgpa(6.0);a.setEligibleDepartments("CSE,ISE,AIML,ECE");a.setLastDate(LocalDate.now().plusMonths(1));jobs.save(a);
   Job b=new Job();b.setCompanyName("TCS");b.setTitle("Assistant System Engineer");b.setDescription("Software development and problem-solving role.");b.setLocation("Bengaluru");b.setSalaryLpa(3.8);b.setMinimumCgpa(6.5);b.setEligibleDepartments("CSE,ISE,AIML");b.setLastDate(LocalDate.now().plusMonths(1));jobs.save(b);
   Job c=new Job();c.setCompanyName("Wipro");c.setTitle("Project Engineer");c.setDescription("Work on application development projects.");c.setLocation("Hyderabad");c.setSalaryLpa(4.0);c.setMinimumCgpa(6.0);c.setEligibleDepartments("CSE,ISE,AIML,ECE");c.setLastDate(LocalDate.now().plusMonths(1));jobs.save(c);
  }
 };}
}
