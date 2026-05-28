package com.virtusa.vrps.service;

import com.virtusa.vrps.entity.User;
import java.util.List;

public interface UserService {


    User authenticate(String email, String password);


    List<User> getUserByRole(String role);


    List<User> getAllUsers();
    User getUserById(int id);
}
