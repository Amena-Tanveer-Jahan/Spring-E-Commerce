package com.techouts.service;

import com.techouts.model.User;
public interface UserService {

    boolean saveUser(User user);
    User authenticate(String email,String password);
    User getUserById(int userId);
    String updateProfile(int userId, String userName, String email, long phnNumber, String address);
    User findByEmail(String email);
}
