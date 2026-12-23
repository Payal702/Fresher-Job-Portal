CREATE DATABASE IF NOT EXISTS fresher_job_portal;
USE fresher_job_portal;

CREATE TABLE IF NOT EXISTS jobs (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(150) NOT NULL,
    company VARCHAR(150) NOT NULL,
    location VARCHAR(120) NOT NULL,
    type VARCHAR(60) NOT NULL,
    salary VARCHAR(80),
    description VARCHAR(2000) NOT NULL
);

CREATE TABLE IF NOT EXISTS applications (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    job_id BIGINT NOT NULL,
    candidate_name VARCHAR(150) NOT NULL,
    email VARCHAR(180) NOT NULL,
    phone VARCHAR(30),
    resume_url VARCHAR(500),
    applied_at DATETIME,
    CONSTRAINT fk_application_job FOREIGN KEY (job_id) REFERENCES jobs(id)
);

INSERT INTO jobs (title, company, location, type, salary, description) VALUES
('Java Developer Trainee', 'CodeBridge Technologies', 'Bengaluru', 'Full-time', '3-4 LPA', 'Fresh graduates with Java basics, OOP concepts and SQL knowledge. Training will be provided.'),
('Frontend Developer Intern', 'PixelCraft Studio', 'Hyderabad', 'Internship', '₹12,000/month', 'Work with HTML, CSS and JavaScript to build responsive web pages.'),
('Graduate Engineer Trainee', 'NextWave Systems', 'Pune', 'Full-time', '3.5 LPA', 'Open to 2026 graduates. Basic programming, communication and problem-solving skills required.');
