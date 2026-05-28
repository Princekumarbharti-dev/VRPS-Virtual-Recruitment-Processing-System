package com.virtusa.vrps.service.impl;

import com.virtusa.vrps.dao.UserDAO;
import com.virtusa.vrps.entity.User;
import com.virtusa.vrps.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserDAO userDAO;






    @Override
    @Transactional(readOnly = true)
    public User authenticate(String email, String password) {
        User user = userDAO.getUserByEmail(email);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }



    @Override
    @Transactional(readOnly = true)
    public List<User> getUserByRole(String role) {
        return userDAO.getUsersByRole(role);
    }
    @Override
    public List<User> getAllUsers() {
        return userDAO.getAllUsers();   // <-- THIS FIXES YOUR ERROR
    }
    @Override
    @Transactional(readOnly = true)
    public User getUserById(int id) {
        return userDAO.getUserById(id);
    }

}
