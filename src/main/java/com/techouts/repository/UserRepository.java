package com.techouts.repository;

import com.techouts.model.User;

public interface UserRepository {
    void save(User user);
    void update(User user);
    User findById(int id);
    User findByEmail(String email);
    User findByPhnNumber(long phnNumber);
}
