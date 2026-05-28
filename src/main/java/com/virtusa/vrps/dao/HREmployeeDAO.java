package com.virtusa.vrps.dao;



import com.virtusa.vrps.entity.HREmployee;

public interface HREmployeeDAO {

    HREmployee getHRById(String employeeId);

    HREmployee validateHREmployee(String employeeId, String email);

}

