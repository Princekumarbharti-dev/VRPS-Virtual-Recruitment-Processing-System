package com.virtusa.vrps.dao;

import com.virtusa.vrps.entity.User;
import java.util.List;

public interface UserDAO {

    void saveUser(User user);

    void updateUser(User user);

    User getUserById(int id);

    User getUserByEmail(String email);

    List<User> getUsersByRole(String role);

    List<User> getAllUsers();// optional: for admin or debugging





}
