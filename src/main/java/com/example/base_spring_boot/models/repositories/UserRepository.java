package com.example.base_spring_boot.models.repositories;

import com.example.base_spring_boot.models.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
