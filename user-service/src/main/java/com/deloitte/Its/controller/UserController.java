package com.deloitte.Its.controller;

import java.util.List;

import com.deloitte.Its.common.Issue;
import com.deloitte.Its.dto.LoginRequestDTO;
import com.deloitte.Its.dto.UserCreateRequestDTO;
import com.deloitte.Its.dto.UserResponseDTO;
import com.deloitte.Its.service.UserService;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@Validated
public class UserController {

  private final UserService userService;

  public UserController(UserService userService) {
    this.userService = userService;
  }

  @PostMapping
  public ResponseEntity<UserResponseDTO> createUser(@Valid @RequestBody UserCreateRequestDTO request) {
    UserResponseDTO created = userService.createUser(request);
    return ResponseEntity.status(HttpStatus.CREATED).body(created);
  }

  @PostMapping("/login")
  public ResponseEntity<UserResponseDTO> login(@Valid @RequestBody LoginRequestDTO request) {
    UserResponseDTO loggedIn = userService.login(request);
    return ResponseEntity.ok(loggedIn);
  }

  @GetMapping
  public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
    return ResponseEntity.ok(userService.getAllUsers());
  }

  @GetMapping("/{userId}")
  public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Long userId) {
    return ResponseEntity.ok(userService.getUserById(userId));
  }

  @GetMapping("/{userId}/issues")
  public ResponseEntity<List<Issue>> getIssuesByUserId(@PathVariable Long userId) {
    return ResponseEntity.ok(userService.getIssuesByUserId(userId));
  }
  @GetMapping("/username/{username}/issues")
  public ResponseEntity<List<Issue>> getIssuesByUsername(@PathVariable String username) {
    return ResponseEntity.ok(userService.getIssuesByUsername(username));
  }
}
