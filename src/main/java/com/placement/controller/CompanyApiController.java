package com.placement.controller;

import com.placement.model.*;
import com.placement.repository.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/company")
@CrossOrigin
public class CompanyApiController {
    private final CompanyRepository companies;
    private final InternshipRepository internships;
    private final InternshipApplicationRepository applications;
    private final InterviewRepository interviews;

    public CompanyApiController(CompanyRepository companies, InternshipRepository internships,
                         InternshipApplicationRepository applications, InterviewRepository interviews) {
        this.companies = companies;
        this.internships = internships;
        this.applications = applications;
        this.interviews = interviews;
    }

    @PostMapping("/auth/register") public Company registerCompany(@RequestBody Company c) {
        if (c.getEmail() == null || c.getEmail().isBlank() || c.getPassword() == null || c.getPassword().length() < 4)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email and password (minimum 4 characters) are required");
        if (companies.findAll().stream().anyMatch(x -> x.getEmail() != null && x.getEmail().equalsIgnoreCase(c.getEmail())))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "A company account with this email already exists");
        return companies.save(c);
    }
    @PostMapping("/auth/login") public Company loginCompany(@RequestBody Map<String,String> d) {
        String email = d.get("email"), password = d.get("password");
        return companies.findAll().stream().filter(c -> c.getEmail() != null && c.getEmail().equalsIgnoreCase(email == null ? "" : email)
                && c.getPassword() != null && c.getPassword().equals(password == null ? "" : password)).findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid company email or password"));
    }

    @GetMapping("/companies") public List<Company> companies() { return companies.findAll(); }
    @PostMapping("/companies") public Company addCompany(@RequestBody Company c) { return companies.save(c); }
    @PutMapping("/companies/{id}") public Company editCompany(@PathVariable Long id, @RequestBody Company c) {
        Company old = companies.findById(id).orElseThrow(() -> missing("Company"));
        old.setName(c.getName()); old.setIndustry(c.getIndustry()); old.setLocation(c.getLocation());
        old.setEmail(c.getEmail()); old.setWebsite(c.getWebsite()); return companies.save(old);
    }
    @DeleteMapping("/companies/{id}") public void deleteCompany(@PathVariable Long id) { companies.deleteById(id); }

    @GetMapping("/internships") public List<Internship> internships() { return internships.findAll(); }
    @PostMapping("/internships") public Internship addInternship(@RequestBody Map<String,String> d) {
        Internship i = new Internship(); i.setTitle(d.get("title")); i.setDepartment(d.get("department"));
        i.setLocation(d.get("location")); i.setStipend(d.get("stipend")); i.setDeadline(d.get("deadline")); i.setType(d.get("type"));
        i.setCompany(companies.findById(Long.valueOf(d.get("companyId"))).orElseThrow(() -> missing("Company")));
        return internships.save(i);
    }
    @PutMapping("/internships/{id}") public Internship editInternship(@PathVariable Long id, @RequestBody Map<String,String> d) {
        Internship i = internships.findById(id).orElseThrow(() -> missing("Internship"));
        i.setTitle(d.get("title")); i.setDepartment(d.get("department")); i.setLocation(d.get("location"));
        i.setStipend(d.get("stipend")); i.setDeadline(d.get("deadline")); i.setType(d.get("type"));
        if (d.get("companyId") != null) i.setCompany(companies.findById(Long.valueOf(d.get("companyId"))).orElseThrow(() -> missing("Company")));
        return internships.save(i);
    }
    @DeleteMapping("/internships/{id}") public void deleteInternship(@PathVariable Long id) { internships.deleteById(id); }

    @GetMapping("/applications") public List<InternshipApplication> applications() { return applications.findAll(); }
    @PostMapping("/applications") public InternshipApplication addApplication(@RequestBody Map<String,String> d) {
        InternshipApplication a = new InternshipApplication(); a.setStudentName(d.get("studentName"));
        a.setStudentEmail(d.get("studentEmail")); a.setDepartment(d.get("department"));
        if (d.get("cgpa") != null && !d.get("cgpa").isBlank()) a.setCgpa(Double.valueOf(d.get("cgpa")));
        a.setStatus(d.getOrDefault("status", "Pending"));
        a.setInternship(internships.findById(Long.valueOf(d.get("internshipId"))).orElseThrow(() -> missing("Internship")));
        return applications.save(a);
    }
    @PatchMapping("/applications/{id}/status") public InternshipApplication applicationStatus(@PathVariable Long id, @RequestBody Map<String,String> d) {
        InternshipApplication a = applications.findById(id).orElseThrow(() -> missing("Application"));
        a.setStatus(d.get("status")); return applications.save(a);
    }
    @DeleteMapping("/applications/{id}") public void deleteApplication(@PathVariable Long id) { applications.deleteById(id); }

    @GetMapping("/interviews") public List<Interview> interviews() { return interviews.findAll(); }
    @PostMapping("/interviews") public Interview addInterview(@RequestBody Map<String,String> d) {
        Interview v = new Interview(); v.setInterviewDate(d.get("interviewDate")); v.setInterviewTime(d.get("interviewTime"));
        v.setMode(d.get("mode")); v.setResult("Scheduled");
        v.setApplication(applications.findById(Long.valueOf(d.get("applicationId"))).orElseThrow(() -> missing("Application")));
        return interviews.save(v);
    }
    @PatchMapping("/interviews/{id}/result") public Interview interviewResult(@PathVariable Long id, @RequestBody Map<String,String> d) {
        Interview v = interviews.findById(id).orElseThrow(() -> missing("Interview"));
        v.setResult(d.get("result")); return interviews.save(v);
    }
    @DeleteMapping("/interviews/{id}") public void deleteInterview(@PathVariable Long id) { interviews.deleteById(id); }

    @GetMapping("/dashboard") public Map<String,Long> dashboard() {
        return Map.of("companies", companies.count(), "internships", internships.count(),
                      "applications", applications.count(), "interviews", interviews.count());
    }
    private ResponseStatusException missing(String what) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, what + " not found");
    }
}
