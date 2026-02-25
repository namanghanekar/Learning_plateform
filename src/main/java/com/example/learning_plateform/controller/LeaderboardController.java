package com.example.learning_plateform.controller;

import com.example.learning_plateform.entity.User;
import com.example.learning_plateform.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class LeaderboardController {

    private final UserService userService;

    @GetMapping("/leaderboard")
    public List<User> leaderboard() {
        return userService.getLeaderboard();
    }
}