package com.virtusa.vrps.dao.impl;

import com.virtusa.vrps.dao.UserDAO;
import com.virtusa.vrps.entity.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class UserDAOImpl implements UserDAO {

    @Autowired
    private SessionFactory sessionFactory;

    private Session getCurrentSession() {
        return sessionFactory.getCurrentSession();
    }

    @Override
    public void saveUser(User user) {
        getCurrentSession().save(user);
    }

    @Override
    public void updateUser(User user) {
        getCurrentSession().update(user);
    }

    @Override
    public User getUserById(int id) {
        return getCurrentSession().get(User.class, id);
    }

    @Override
    public User getUserByEmail(String email) {
        String hql = "FROM User u WHERE u.email = :email";
        Query<User> query = getCurrentSession().createQuery(hql, User.class);
        query.setParameter("email", email);
        return query.uniqueResult();
    }

    @Override
    public List<User> getUsersByRole(String role) {
        String hql = "FROM User u WHERE u.role = :role";
        Query<User> query = getCurrentSession().createQuery(hql, User.class);
        query.setParameter("role", role);
        return query.list();
    }

    @Override
    public List<User> getAllUsers() {
        String hql = "FROM User";
        Query<User> query = getCurrentSession().createQuery(hql, User.class);
        return query.list();
    }



    }


