package com.virtusa.vrps.service.impl;

import com.virtusa.vrps.dao.JobDAO;
import com.virtusa.vrps.entity.Job;
import com.virtusa.vrps.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class JobServiceImpl implements JobService {

    @Autowired
    private JobDAO jobDAO;

    @Override
    @Transactional
    public void postJob(Job job) {
        jobDAO.postJob(job);
    }



    @Override
    @Transactional(readOnly = true)
    public Job getJobById(int id) {
        return jobDAO.getJobById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Job> getAllJobs() {
        return jobDAO.getAllJobs();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Job> getAllJobsByHR(String hrName) {
        return jobDAO.getAllJobsByHR(hrName);
    }

    public void setJobOpenStatus(int jobId, boolean status) {
        Job job = jobDAO.getJobById(jobId);
        if (job != null) {
            job.setOpenForApplication(status);
            jobDAO.updateJob(job); // Or save depending on your DAO
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<Job> getAllOpenJobs() {
        return jobDAO.getAllOpenJobs(); // only jobs where openForApplication = true
    }




}
