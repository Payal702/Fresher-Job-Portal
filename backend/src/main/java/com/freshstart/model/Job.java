package com.freshstart.model;

import jakarta.persistence.*;

@Entity
@Table(name = "jobs")
public class Job {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String company;
    private String location;
    private String type;
    private String salary;
    @Column(length = 2000)
    private String description;

    public Job() {}
    public Long getId(){return id;}
    public void setId(Long id){
    this.id = id;
    } 
    public String getTitle(){return title;}
    public void setTitle(String v){title=v;}
    public String getCompany(){return company;}
    public void setCompany(String v){company=v;}
    public String getLocation(){return location;}
    public void setLocation(String v){location=v;}
    public String getType(){return type;}
    public void setType(String v){type=v;}
    public String getSalary(){return salary;}
    public void setSalary(String v){salary=v;}
    public String getDescription(){return description;}
    public void setDescription(String v){description=v;}
}
