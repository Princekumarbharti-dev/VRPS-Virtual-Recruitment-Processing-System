package com.virtusa.vrps.service;

import com.virtusa.vrps.entity.StageAssignment;
import java.util.List;

public interface StageAssignmentService {
    void save(StageAssignment assignment);

    StageAssignment getById(int id);

    List<StageAssignment> getAssignmentsByApplicationId(int applicationId);

    List<StageAssignment> getAssignmentsByTechEmployeeId(int techEmployeeId);

    StageAssignment getAssignmentByStage(int applicationId, int stageIndex);


}


