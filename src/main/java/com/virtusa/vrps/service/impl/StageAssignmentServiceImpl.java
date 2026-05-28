package com.virtusa.vrps.service.impl;
import com.virtusa.vrps.dao.StageAssignmentDAO;
import com.virtusa.vrps.entity.StageAssignment;
import com.virtusa.vrps.service.StageAssignmentService;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class StageAssignmentServiceImpl implements StageAssignmentService {

    @Autowired
    private StageAssignmentDAO stageAssignmentDAO;
    @Autowired
    private SessionFactory sessionFactory;

    @Override
    @Transactional
    public void save(StageAssignment assignment) {
        stageAssignmentDAO.save(assignment);
    }

    @Override
    @Transactional(readOnly = true)
    public StageAssignment getById(int id) {
        return stageAssignmentDAO.getById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<StageAssignment> getAssignmentsByApplicationId(int applicationId) {
        return stageAssignmentDAO.getAssignmentsByApplicationId(applicationId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<StageAssignment> getAssignmentsByTechEmployeeId(int techEmployeeId) {
        return stageAssignmentDAO.getAssignmentsByTechEmployeeId(techEmployeeId);
    }

    @Override
    @Transactional(readOnly = true)
    public StageAssignment getAssignmentByStage(int applicationId, int stageIndex) {
        // ✅ Use DAO method instead of sessionFactory
        return stageAssignmentDAO.getAssignmentByStage(applicationId, stageIndex);
    }

}
