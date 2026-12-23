# FreshStart – Job Portal for Freshers

A beginner-friendly full-stack project using:
- Frontend: HTML, CSS, JavaScript
- Backend: Java 17 + Spring Boot + Spring Data JPA
- Database: MySQL

## Features
1. List jobs for freshers and internships.
2. Search jobs by keyword and location.
3. Post a demo job as an employer.
4. Apply for a job with candidate details and a resume URL.
5. Save jobs and applications in MySQL.

## Folder structure
- `frontend/` – website files
- `backend/` – Spring Boot Java application
- `database/` – MySQL schema and sample jobs

## Requirements
- JDK 17+
- Maven 3.6+
- MySQL 8+
- VS Code or IntelliJ IDEA

## Run the database
1. Open MySQL Workbench.
2. Open and execute `database/schema.sql`.
3. Edit `backend/src/main/resources/application.properties`.
4. Replace `YOUR_MYSQL_PASSWORD` with your local MySQL password.
   Also update the username if it is not `root`.

## Run the Java backend
Open a terminal in the `backend` folder and run:
```bash
mvn spring-boot:run
```
The API runs at `http://localhost:8080`.

## Run the frontend
Open `frontend/index.html` in a browser (Live Server extension is recommended).
The page calls the API at `http://localhost:8080/api`.

## Main API endpoints
- `GET /api/jobs` – list jobs
- `GET /api/jobs?keyword=java&location=Pune` – search jobs
- `POST /api/jobs` – create a job
- `POST /api/applications` – submit an application

## Example job JSON
```json
{
  "title": "Python Developer Intern",
  "company": "Example Tech",
  "location": "Bhubaneswar",
  "type": "Internship",
  "salary": "₹10,000/month",
  "description": "Python basics and SQL knowledge required."
}
```

## Important project notes
- This is a learning/demo project, not a production-ready recruitment platform.
- Employer posting and candidate applications are not protected by login yet.
- Resume is stored as a URL, not uploaded as a file.
- Before deploying publicly, add authentication, authorization, validation, rate limiting, secure CORS settings and privacy protections.
