package com.virtusa.vrps.dao;

import com.virtusa.vrps.entity.Application;
import java.util.Date;
import java.util.List;

public interface ApplicationDAO {

    void saveApplication(Application application);

    void updateApplication(Application application);

    Application getApplicationById(int id);

    List<Application> getAllApplications();

    List<Application> getApplicationsByJob(int jobId);

    List<Application> getApplicationsByCandidateId(int candidateId);

    // ❌ Removed old method getApplicationsByTechEmployeeId (no more single tech field)

    List<Application> getApplicationsByStatus(String status);

    List<Application> getApplicationsByDateRange(Date start, Date end);

    List<String> getAllDistinctStatuses();
}
