-- Optional MySQL schema reference. Default application uses embedded H2 for one-command startup.
CREATE DATABASE IF NOT EXISTS placement_db;
USE placement_db;

CREATE TABLE student (
 id BIGINT PRIMARY KEY AUTO_INCREMENT,
 full_name VARCHAR(150) NOT NULL,
 email VARCHAR(180) NOT NULL UNIQUE,
 password VARCHAR(255) NOT NULL,
 department VARCHAR(80) NOT NULL,
 cgpa DECIMAL(3,2),
 phone VARCHAR(30),
 skills VARCHAR(1000),
 resume_url VARCHAR(500)
);

CREATE TABLE job (
 id BIGINT PRIMARY KEY AUTO_INCREMENT,
 company_name VARCHAR(150) NOT NULL,
 title VARCHAR(150) NOT NULL,
 description TEXT,
 location VARCHAR(150) NOT NULL,
 salary_lpa DECIMAL(8,2),
 minimum_cgpa DECIMAL(3,2),
 eligible_departments VARCHAR(500),
 last_date DATE,
 active BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE job_application (
 id BIGINT PRIMARY KEY AUTO_INCREMENT,
 student_id BIGINT NOT NULL,
 job_id BIGINT NOT NULL,
 applied_at DATETIME,
 status VARCHAR(40) DEFAULT 'APPLIED',
 CONSTRAINT fk_app_student FOREIGN KEY(student_id) REFERENCES student(id),
 CONSTRAINT fk_app_job FOREIGN KEY(job_id) REFERENCES job(id),
 CONSTRAINT uq_student_job UNIQUE(student_id,job_id)
);

CREATE TABLE placement_record (
 id BIGINT PRIMARY KEY AUTO_INCREMENT,
 application_id BIGINT NOT NULL UNIQUE,
 offer_role VARCHAR(150),
 package_lpa DECIMAL(8,2),
 joining_date DATE,
 remarks VARCHAR(1000),
 CONSTRAINT fk_placement_application FOREIGN KEY(application_id) REFERENCES job_application(id)
);
