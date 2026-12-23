package com.freshstart.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "applications")
public class JobApplication {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long jobId;
    private String candidateName;
    private String email;
    private String phone;
    private String resumeUrl;
    private LocalDateTime appliedAt = LocalDateTime.now();

    public JobApplication() {}
    public Long getId(){return id;}
    public void setId(Long id){
    this.id = id;
    }
    public Long getJobId(){return jobId;}
    public void setJobId(Long v){jobId=v;}
    public String getCandidateName(){return candidateName;}
    public void setCandidateName(String v){candidateName=v;}
    public String getEmail(){return email;}
    public void setEmail(String v){email=v;}
    public String getPhone(){return phone;}
    public void setPhone(String v){phone=v;}
    public String getResumeUrl(){return resumeUrl;}
    public void setResumeUrl(String v){resumeUrl=v;}
    public LocalDateTime getAppliedAt(){return appliedAt;}
}
