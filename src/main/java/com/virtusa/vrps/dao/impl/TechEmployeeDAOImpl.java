package com.virtusa.vrps.dao.impl;


import com.virtusa.vrps.dao.TechEmployeeDAO;
import com.virtusa.vrps.entity.TechEmployee;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional
public class TechEmployeeDAOImpl implements TechEmployeeDAO {

    @Autowired
    private SessionFactory sessionFactory;

    private Session getSession() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    public TechEmployee getTechById(String employeeId) {
        return getSession().get(TechEmployee.class, employeeId);
    }

    @Override
    public TechEmployee validateTechEmployee(String employeeId, String email) {
        String hql = "FROM TechEmployee t WHERE t.employeeId = :id AND t.email = :email";

        Query<TechEmployee> query = getSession().createQuery(hql, TechEmployee.class);
        query.setParameter("id", employeeId);
        query.setParameter("email", email);

        return query.uniqueResult();
    }
}
