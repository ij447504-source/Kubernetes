package com.example.kubernetes.repository;

import com.example.kubernetes.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
