package com.aibootcamp.capstone.mysql.repo;

import com.aibootcamp.capstone.mysql.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
}
