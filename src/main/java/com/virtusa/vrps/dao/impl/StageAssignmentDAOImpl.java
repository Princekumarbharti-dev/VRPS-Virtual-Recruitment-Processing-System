package com.virtusa.vrps.dao.impl;



import com.virtusa.vrps.dao.StageAssignmentDAO;
import com.virtusa.vrps.entity.StageAssignment;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;

@Repository
public class StageAssignmentDAOImpl implements StageAssignmentDAO {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    @Transactional
    public void save(StageAssignment assignment) {
        sessionFactory.getCurrentSession().saveOrUpdate(assignment);
    }

    @Override
    @Transactional(readOnly = true)
    public StageAssignment getById(int id) {
        return sessionFactory.getCurrentSession().get(StageAssignment.class, id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<StageAssignment> getAssignmentsByApplicationId(int applicationId) {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM StageAssignment sa WHERE sa.application.id = :appId", StageAssignment.class)
                .setParameter("appId", applicationId)
                .list();
    }

    @Override
    @Transactional(readOnly = true)
    public List<StageAssignment> getAssignmentsByTechEmployeeId(int techEmployeeId) {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM StageAssignment sa WHERE sa.techEmployee.id = :techId", StageAssignment.class)
                .setParameter("techId", techEmployeeId)
                .list();
    }

    @Override
    @Transactional(readOnly = true)
    public StageAssignment getAssignmentByStage(int applicationId, int stageIndex) {
        List<StageAssignment> list = sessionFactory.getCurrentSession()
                .createQuery("FROM StageAssignment sa WHERE sa.application.id = :appId AND sa.stageIndex = :stageIdx", StageAssignment.class)
                .setParameter("appId", applicationId)
                .setParameter("stageIdx", stageIndex)
                .list();
        return list.isEmpty() ? null : list.get(0);
    }
}


