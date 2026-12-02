package com.placement.service;
import com.placement.model.Student; import com.placement.repository.StudentRepository;
import org.springframework.stereotype.Service; import java.util.*;
@Service
public class StudentService {
 private final StudentRepository repo;
 public StudentService(StudentRepository repo){this.repo=repo;}
 public List<Student> all(){return repo.findAll();}
 public Student get(Long id){return repo.findById(id).orElseThrow(()->new NoSuchElementException("Student not found"));}
 public Student register(Student s){if(repo.existsByEmail(s.getEmail())) throw new IllegalArgumentException("Email is already registered"); return repo.save(s);}
 public Student update(Long id, Student input){Student s=get(id); s.setFullName(input.getFullName());s.setDepartment(input.getDepartment());s.setCgpa(input.getCgpa());s.setPhone(input.getPhone());s.setSkills(input.getSkills());s.setResumeUrl(input.getResumeUrl());return repo.save(s);}
 public Student login(String email,String password){return repo.findByEmail(email).filter(s->s.getPassword().equals(password)).orElseThrow(()->new IllegalArgumentException("Invalid email or password"));}
}
