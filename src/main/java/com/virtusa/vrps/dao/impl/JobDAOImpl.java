package com.virtusa.vrps.dao.impl;

import com.virtusa.vrps.dao.JobDAO;
import com.virtusa.vrps.entity.Job;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class JobDAOImpl implements JobDAO {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    @Transactional
    public void postJob(Job job) {
        sessionFactory.getCurrentSession().save(job);
    }

    @Override
    @Transactional
    public void updateJob(Job job) {
        sessionFactory.getCurrentSession().update(job);
    }

    @Override
    @Transactional
    public void deleteJob(int id) {
        Job job = sessionFactory.getCurrentSession().get(Job.class, id);
        if (job != null) {
            sessionFactory.getCurrentSession().delete(job);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Job getJobById(int id) {
        return sessionFactory.getCurrentSession().get(Job.class, id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Job> getAllJobs() {
        return sessionFactory.getCurrentSession().createQuery("from Job", Job.class).list();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Job> getAllJobsByHR(String hrName) {
        return sessionFactory.getCurrentSession()
                .createQuery("from Job where postedBy = :hrName", Job.class)
                .setParameter("hrName", hrName)
                .list();
    }
//    public List<Job> getAllOpenJobs() {
//        String hql = "FROM Job j WHERE j.openForApplication = true";
//        return sessionFactory.getCurrentSession().createQuery(hql, Job.class).getResultList();
//    }
    @Override
    @Transactional(readOnly = true)
    public List<Job> getAllOpenJobs() {
        String hql = "FROM Job j WHERE j.openForApplication = true";
        return sessionFactory.getCurrentSession().createQuery(hql, Job.class).getResultList();
    }



}
