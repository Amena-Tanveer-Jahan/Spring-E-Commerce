package com.techouts.service_implementation;

import com.techouts.repository.UserRepository;
import com.techouts.model.User;
import com.techouts.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    @Override
    public boolean saveUser(User user) {
        if (user == null || user.getEmail() == null || user.getPassword() == null || user.getPhnNumber() <= 0) {
            return false;
        }

        String normalizedEmail = user.getEmail().trim().toLowerCase();
        user.setEmail(normalizedEmail);

        if (userRepository.findByEmail(normalizedEmail) != null || userRepository.findByPhnNumber(user.getPhnNumber()) != null) {
            return false;
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return true;
    }

    @Transactional
    @Override
    public User authenticate(String email, String password) {
        if (email == null || password == null) {
            return null;
        }
        User user = userRepository.findByEmail(email.trim().toLowerCase());
        if (user == null) {
            return null;
        }
        return passwordEncoder.matches(password, user.getPassword()) ? user : null;
    }

    @Transactional(readOnly = true)
    @Override
    public User getUserById(int userId) {
        return userRepository.findById(userId);
    }

    @Transactional
    @Override
    public String updateProfile(int userId, String userName, String email, long phnNumber, String address) {
        User user = userRepository.findById(userId);
        if (user == null) {
            return "User not found.";
        }
        if (email == null || email.isBlank()) {
            return "Email is required.";
        }
        String normalizedEmail = email.trim().toLowerCase();

        User emailOwner = userRepository.findByEmail(normalizedEmail);
        if (emailOwner != null && emailOwner.getUserId() != userId) {
            return "Email already exists.";
        }

        User phoneOwner = userRepository.findByPhnNumber(phnNumber);
        if (phoneOwner != null && phoneOwner.getUserId() != userId) {
            return "Phone number already exists.";
        }

        user.setUserName(userName);
        user.setEmail(normalizedEmail);
        user.setPhnNumber(phnNumber);
        user.setAddress(address);
        userRepository.update(user);
        return "SUCCESS";
    }

    @Transactional(readOnly = true)
    @Override
    public User findByEmail(String email) {
        if (email == null) {
            return null;
        }
        return userRepository.findByEmail(email.trim().toLowerCase());
    }
}
