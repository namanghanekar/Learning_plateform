package com.example.learning_plateform.service;

import com.example.learning_plateform.entity.User;
import com.example.learning_plateform.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<User> getLeaderboard() {

        return userRepository.findAll()
                .stream()
                .sorted(Comparator.comparingInt(User::getPoints).reversed())
                .toList();
    }
}