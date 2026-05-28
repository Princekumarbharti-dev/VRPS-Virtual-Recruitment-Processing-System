package com.virtusa.vrps.dao;


import com.virtusa.vrps.entity.TechEmployee;

public interface TechEmployeeDAO {

    TechEmployee getTechById(String employeeId);

    TechEmployee validateTechEmployee(String employeeId, String email);

}

