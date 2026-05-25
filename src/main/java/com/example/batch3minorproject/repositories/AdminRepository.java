package com.example.batch3minorproject.repositories;

import com.example.batch3minorproject.models.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepository  extends JpaRepository<Admin, Long> {
}
