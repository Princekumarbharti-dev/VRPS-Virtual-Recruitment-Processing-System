package com.virtusa.vrps.dao;

import com.virtusa.vrps.entity.Job;

import java.util.List;

public interface JobDAO {

    void postJob(Job job);

    void updateJob(Job job);  // added

    void deleteJob(int id);   // added

    Job getJobById(int id);

    List<Job> getAllJobs();

    List<Job> getAllJobsByHR(String hrName);  // added
    public List<Job> getAllOpenJobs();

}
