package com.virtusa.vrps.dao.impl;

import com.virtusa.vrps.dao.HREmployeeDAO;
import com.virtusa.vrps.entity.HREmployee;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional
public class HREmployeeDAOImpl implements HREmployeeDAO {

    @Autowired
    private SessionFactory sessionFactory;

    private Session getSession() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    public HREmployee getHRById(String employeeId) {
        return getSession().get(HREmployee.class, employeeId);
    }

    @Override
    public HREmployee validateHREmployee(String employeeId, String email) {
        String hql = "FROM HREmployee h WHERE h.employeeId = :id AND h.email = :email";

        Query<HREmployee> query = getSession().createQuery(hql, HREmployee.class);
        query.setParameter("id", employeeId);
        query.setParameter("email", email);

        return query.uniqueResult();
    }
}
