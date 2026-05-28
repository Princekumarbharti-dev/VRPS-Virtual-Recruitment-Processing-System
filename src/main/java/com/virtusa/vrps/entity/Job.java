package com.virtusa.vrps.entity;

import javax.persistence.*;

@Entity
@Table(name = "jobs")
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String title;
    private String description;
    private String location;
    private String salary;
    private String postedBy;

    private boolean openForApplication = true; // default true

    public Job() {}

    // Constructor without openForApplication parameter (defaults to true)
    public Job(String title, String description, String location, String salary, String postedBy) {
        this.title = title;
        this.description = description;
        this.location = location;
        this.salary = salary;
        this.postedBy = postedBy;
        this.openForApplication = true; // ensure new jobs are open by default
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getSalary() { return salary; }
    public void setSalary(String salary) { this.salary = salary; }

    public String getPostedBy() { return postedBy; }
    public void setPostedBy(String postedBy) { this.postedBy = postedBy; }

    public boolean isOpenForApplication() { return openForApplication; }
    public void setOpenForApplication(boolean openForApplication) { this.openForApplication = openForApplication; }
}
