package com.example.My_Users.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.My_Users.entity.Admin;

import java.util.Optional;
public interface AdminRepository extends JpaRepository<Admin, Long> {
   Optional<Admin> findByAdminemail(String adminemail);
}