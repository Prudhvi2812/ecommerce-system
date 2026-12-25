package com.example.user_service1.controller;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @GetMapping("/{userId}")
    public Map<String, Object> getUser(
            @PathVariable Long userId) {

        return Map.of(
                "userId", userId,
                "name", "Rahul",
                "email", "rahul@gmail.com"
        );
    }
}
