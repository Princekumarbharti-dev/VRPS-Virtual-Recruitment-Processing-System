package com.virtusa.vrps.service;

import com.virtusa.vrps.entity.Job;

import java.util.List;

public interface JobService {

    void postJob(Job job);

   // void updateJob(Job job); // added

    //void deleteJob(int id); // added

    Job getJobById(int id);

    List<Job> getAllJobs();

    List<Job> getAllJobsByHR(String hrName);// optional for HR dashboard

    void setJobOpenStatus(int jobId, boolean status);

    public List<Job> getAllOpenJobs();
}
