package com.interview.bbl_tech_interview_0226.controller;

import com.interview.bbl_tech_interview_0226.model.db.UserProfileEntity;
import com.interview.bbl_tech_interview_0226.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    @GetMapping
    public ResponseEntity<List<UserProfileEntity>> getAllUser() {
        return ResponseEntity.of();
    }
}
