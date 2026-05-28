package com.virtusa.vrps.entity;

import javax.persistence.*;

@Entity
@Table(name = "stage_assignment")
public class StageAssignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private int stageIndex; // 0 = Stage 1, 1 = Stage 2...

    @ManyToOne
    @JoinColumn(name = "tech_employee_id")
    private User techEmployee;

    @ManyToOne
    @JoinColumn(name = "application_id")
    private Application application;

    private String status;  // IN_PROGRESS / Qualified / Disqualified

    private String reviewComments;

    @ManyToOne
    @JoinColumn(name = "assigned_by") // HR who assigned
    private User assignedBy;

    public StageAssignment() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getStageIndex() { return stageIndex; }
    public void setStageIndex(int stageIndex) { this.stageIndex = stageIndex; }

    public User getTechEmployee() { return techEmployee; }
    public void setTechEmployee(User techEmployee) { this.techEmployee = techEmployee; }

    public Application getApplication() { return application; }
    public void setApplication(Application application) { this.application = application; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getReviewComments() { return reviewComments; }
    public void setReviewComments(String reviewComments) { this.reviewComments = reviewComments; }

    public User getAssignedBy() { return assignedBy; }
    public void setAssignedBy(User assignedBy) { this.assignedBy = assignedBy; }
}
