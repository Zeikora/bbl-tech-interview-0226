package com.interview.bbl_tech_interview_0226.controller;

import com.interview.bbl_tech_interview_0226.model.dto.request.UserProfileReqDto;
import com.interview.bbl_tech_interview_0226.model.dto.response.UserProfileResDto;
import com.interview.bbl_tech_interview_0226.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;
import java.util.Optional;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    @GetMapping
    public ResponseEntity<List<UserProfileResDto>> getAll() {
        return ResponseEntity.of(Optional.ofNullable(userService.getAll()));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserProfileResDto> getUserById(@PathVariable Long userId) {
        return ResponseEntity.ok(userService.getById(userId));
    }

    @PostMapping()
    public ResponseEntity<UserProfileResDto> createUser(
            @Valid @RequestBody UserProfileReqDto reqDto,
            UriComponentsBuilder uriBuilder
            ) {
        UserProfileResDto user = userService.createUser(reqDto);
        var location = uriBuilder
                .path("/users/{id}")
                .buildAndExpand(user.getId())
                .toUri();

        return ResponseEntity.created(location).body(user);
    }

    @PutMapping("/{userId}")
    public ResponseEntity<UserProfileResDto> updateUser(
            @PathVariable Long userId,
            @Valid @RequestBody UserProfileReqDto req
    ) {
        return ResponseEntity.ok(userService.updateUser(userId, req));
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long userId) {
        userService.deleteUser(userId);
        return ResponseEntity.noContent().build();
    }
}
