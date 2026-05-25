package com.example.batch3minorproject.services;

import com.example.batch3minorproject.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, String> {
}
