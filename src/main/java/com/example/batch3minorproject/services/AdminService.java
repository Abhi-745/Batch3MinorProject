package com.example.batch3minorproject.services;

import com.example.batch3minorproject.models.Admin;
import com.example.batch3minorproject.models.Authority;
import com.example.batch3minorproject.models.Student;
import com.example.batch3minorproject.models.User;
import com.example.batch3minorproject.repositories.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminService {

    @Autowired
    UserService userService;

    @Autowired
    AdminRepository adminRepository;

    public Long createAdmin(Admin admin) {

        User user = this.userService.createUser(admin.getUser(), Authority.ADMIN);
        admin.setUser(user);
        return this.adminRepository.save(admin).getId();
    }
}
