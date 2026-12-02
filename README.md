# CampusConnect – Complete Placement & Internship Management System

This project combines the supplied Student Placement module and Company/Internship module in one Spring Boot application and one H2 database.

## Run
Requirements: JDK 17+ and Maven 3.9+.

From this folder run:

```bash
mvn spring-boot:run
```

Open:
- Portal chooser: http://localhost:8080/
- Student portal: http://localhost:8080/student.html
- Company portal: http://localhost:8080/company.html
- H2 console: http://localhost:8080/h2-console

H2 console JDBC URL: `jdbc:h2:file:./data/placementdb`, user `sa`, leave password blank.

## Included modules

### Student placement
Student registration/login/profile, placement job listings, eligibility checking, placement applications and placement records.
API base: `/api` (for example `/api/students`, `/api/jobs`, `/api/applications`, `/api/placements`).

### Company and internship
Company management, internship listings, internship applications, applicant status, interview scheduling and interview results.
API base: `/api/company` (for example `/api/company/companies`, `/api/company/internships`, `/api/company/applications`, `/api/company/interviews`, `/api/company/dashboard`).

The company dashboard in the supplied source is an administrative workspace rather than an authenticated company-user system. The original supplied features and layout are retained; this merge does not invent company credentials or claim that authentication exists for company users.

## Notes
- Both modules use the same Spring Boot application and database file.
- The company API has its own `/api/company` prefix so its `/applications` endpoint does not conflict with the student placement `/api/applications` endpoint.
- The supplied company module's `target/` build output is not copied; Maven recreates it during the build.
