package com.aibootcamp.capstone.service;

import com.aibootcamp.capstone.mysql.entity.User;
import com.aibootcamp.capstone.mysql.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public ResponseEntity<User> getUserById(int id) {
        User user = userRepository.findById(id).orElse(null);
        if(user == null)
            return ResponseEntity.notFound().build();
        else
            return ResponseEntity.ok(user);

    }
}
