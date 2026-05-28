package com.virtusa.vrps.dao.impl;



import com.virtusa.vrps.dao.RoleDAO;
import com.virtusa.vrps.entity.Role;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class RoleDAOImpl implements RoleDAO {

    @Autowired
    private SessionFactory sessionFactory;

    private Session getCurrentSession() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    public List<Role> getAllRoles() {
        String hql = "FROM Role";
        Query<Role> query = getCurrentSession().createQuery(hql, Role.class);
        return query.list();
    }
}

