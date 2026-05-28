package com.virtusa.vrps.service.impl;

import com.virtusa.vrps.dao.ApplicationDAO;
import com.virtusa.vrps.entity.Application;
import com.virtusa.vrps.service.ApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
public class ApplicationServiceImpl implements ApplicationService {

    @Autowired
    private ApplicationDAO applicationDAO;

    @Override
    @Transactional
    public void apply(Application application) {
        application.setStatus("Stage 1 Pending");
        application.setCurrentStageIndex(0);
        application.setApplicationDate(new Date());
        applicationDAO.saveApplication(application);
    }

    @Override
    @Transactional
    public void updateApplication(Application application) {
        applicationDAO.updateApplication(application);
    }

    @Override
    @Transactional(readOnly = true)
    public Application getApplication(int id) {
        return applicationDAO.getApplicationById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Application> getApplicationsByJob(int jobId) {
        return applicationDAO.getApplicationsByJob(jobId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Application> getApplicationsByCandidateId(int candidateId) {
        return applicationDAO.getApplicationsByCandidateId(candidateId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Application> getApplicationsByStatus(String status) {
        return applicationDAO.getApplicationsByStatus(status);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Application> getApplicationsByDateRange(Date start, Date end) {
        return applicationDAO.getApplicationsByDateRange(start, end);
    }

    @Override
    @Transactional(readOnly = true)
    public List<String> getAllDistinctStatuses() {
        return applicationDAO.getAllDistinctStatuses();
    }

    // ===== MULTI-STAGE UPDATE =====
    @Override
    @Transactional
    public void updateStage(Application application, int newStageIndex, String status, String review) {

        application.setCurrentStageIndex(newStageIndex);
        application.setStatus(status);
        application.setReview(review);

        // If final stage and Qualified → Selected
        if (status.contains("Qualified") && newStageIndex == 4) {
            application.setStatus("Selected");
        }

        applicationDAO.updateApplication(application);
    }
}
