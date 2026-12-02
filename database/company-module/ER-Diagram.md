# ER Diagram

```mermaid
erDiagram
  COMPANY ||--o{ INTERNSHIP : offers
  INTERNSHIP ||--o{ INTERNSHIP_APPLICATION : receives
  INTERNSHIP_APPLICATION ||--o{ INTERVIEW : schedules
  COMPANY { bigint id PK string name string industry string location string email }
  INTERNSHIP { bigint id PK bigint company_id FK string title string department string stipend }
  INTERNSHIP_APPLICATION { bigint id PK bigint internship_id FK string student_name string student_email string status }
  INTERVIEW { bigint id PK bigint application_id FK string interview_date string interview_time string result }
```
