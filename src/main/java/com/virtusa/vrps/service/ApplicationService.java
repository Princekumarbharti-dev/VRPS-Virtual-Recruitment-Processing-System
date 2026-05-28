package com.virtusa.vrps.service;

import com.virtusa.vrps.entity.Application;
import java.util.Date;
import java.util.List;

public interface ApplicationService {

    void apply(Application application);

    void updateApplication(Application application);

    Application getApplication(int id);

    List<Application> getApplicationsByJob(int jobId);

    List<Application> getApplicationsByCandidateId(int candidateId);

    List<Application> getApplicationsByStatus(String status);

    List<Application> getApplicationsByDateRange(Date start, Date end);

    List<String> getAllDistinctStatuses();

    // NEW — multi-stage: move candidate to a new stage
    void updateStage(Application application, int newStageIndex, String status, String review);
}
