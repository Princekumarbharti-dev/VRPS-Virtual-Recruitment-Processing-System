package com.virtusa.vrps.entity;

import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "application")
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "job_id")
    private Job job;

    @ManyToOne
    @JoinColumn(name = "candidate_id")
    private User candidate;

    // ❌ REMOVED: techEmployee field (single assignment won't support multi-stage)
    // private User techEmployee;

    @Column(length = 1000)
    private String resumeText;

    @Column(length = 50)
    private String status; // Current stage result

    @Column(length = 1000)
    private String review;

    @Column(length = 100)
    private String college;

    @Column(length = 50)
    private String branch;

    @Column(length = 10)
    private String passedOutYear;

    @Column(length = 10)
    private String noticePeriod;

    @Column(length = 5)
    private String cgpa;

    @Column(length = 500)
    private String skills;

    @Column(length = 100)
    private String prevOrg;

    @Temporal(TemporalType.DATE)
    @Column(name = "application_date")
    private Date applicationDate;

    // NEW FIELD: multi-stage support
    private int currentStageIndex = 0;

    // NEW FIELD: list of interviewers per stage
    @OneToMany(mappedBy = "application", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<StageAssignment> stageAssignments;

    // ================== GETTERS & SETTERS ==================

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Job getJob() { return job; }
    public void setJob(Job job) { this.job = job; }

    public User getCandidate() { return candidate; }
    public void setCandidate(User candidate) { this.candidate = candidate; }

    public String getResumeText() { return resumeText; }
    public void setResumeText(String resumeText) { this.resumeText = resumeText; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getReview() { return review; }
    public void setReview(String review) { this.review = review; }

    public String getCollege() { return college; }
    public void setCollege(String college) { this.college = college; }

    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }

    public String getPassedOutYear() { return passedOutYear; }
    public void setPassedOutYear(String passedOutYear) { this.passedOutYear = passedOutYear; }

    public String getNoticePeriod() { return noticePeriod; }
    public void setNoticePeriod(String noticePeriod) { this.noticePeriod = noticePeriod; }

    public String getCgpa() { return cgpa; }
    public void setCgpa(String cgpa) { this.cgpa = cgpa; }

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }

    public String getPrevOrg() { return prevOrg; }
    public void setPrevOrg(String prevOrg) { this.prevOrg = prevOrg; }

    public Date getApplicationDate() { return applicationDate; }
    public void setApplicationDate(Date applicationDate) { this.applicationDate = applicationDate; }

    public int getCurrentStageIndex() { return currentStageIndex; }
    public void setCurrentStageIndex(int currentStageIndex) { this.currentStageIndex = currentStageIndex; }

    public List<StageAssignment> getStageAssignments() { return stageAssignments; }
    public void setStageAssignments(List<StageAssignment> stageAssignments) { this.stageAssignments = stageAssignments; }
}
