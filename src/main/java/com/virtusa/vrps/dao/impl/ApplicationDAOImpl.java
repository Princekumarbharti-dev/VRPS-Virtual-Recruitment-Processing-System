package com.virtusa.vrps.dao.impl;

import com.virtusa.vrps.dao.ApplicationDAO;
import com.virtusa.vrps.entity.Application;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Repository
public class ApplicationDAOImpl implements ApplicationDAO {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    @Transactional
    public void saveApplication(Application application) {
        sessionFactory.getCurrentSession().save(application);
    }

    @Override
    @Transactional
    public void updateApplication(Application application) {
        sessionFactory.getCurrentSession().update(application);
    }

    @Override
    @Transactional(readOnly = true)
    public Application getApplicationById(int id) {
        return sessionFactory.getCurrentSession().get(Application.class, id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Application> getAllApplications() {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM Application", Application.class)
                .list();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Application> getApplicationsByJob(int jobId) {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM Application a WHERE a.job.id = :jobId", Application.class)
                .setParameter("jobId", jobId)
                .list();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Application> getApplicationsByCandidateId(int candidateId) {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM Application a WHERE a.candidate.id = :candId", Application.class)
                .setParameter("candId", candidateId)
                .list();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Application> getApplicationsByStatus(String status) {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM Application a WHERE a.status = :status", Application.class)
                .setParameter("status", status)
                .list();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Application> getApplicationsByDateRange(Date start, Date end) {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM Application a WHERE a.applicationDate BETWEEN :start AND :end", Application.class)
                .setParameter("start", start)
                .setParameter("end", end)
                .list();
    }

    @Override
    @Transactional(readOnly = true)
    public List<String> getAllDistinctStatuses() {
        return sessionFactory.getCurrentSession()
                .createQuery("SELECT DISTINCT a.status FROM Application a", String.class)
                .list();
    }
}
