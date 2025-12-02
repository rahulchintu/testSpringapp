package org.rahul.service.Impl;

import org.rahul.Entity.Users;
import org.rahul.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepo userRepo;

    public Users registerUser(Users user) {
        userRepo.save(user);
        return user;
    }
}
