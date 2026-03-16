package com.deloitte.Its.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.deloitte.Its.client.IssueClient;
import com.deloitte.Its.common.Issue;
import com.deloitte.Its.dto.LoginRequestDTO;
import com.deloitte.Its.dto.UserCreateRequestDTO;
import com.deloitte.Its.dto.UserResponseDTO;
import com.deloitte.Its.entity.User;
import com.deloitte.Its.entity.UserRole;
import com.deloitte.Its.exception.BadRequestException;
import com.deloitte.Its.exception.NotFoundException;
import com.deloitte.Its.exception.ServiceUnavailableException;
import com.deloitte.Its.repo.UserRepository;
import com.deloitte.Its.service.UserService;

import feign.FeignException;

@Service
@Transactional
public class UserServiceImpl implements UserService {

  private static final int ROLE_PROJECT_OWNER = 0;

  private final UserRepository userRepository;
  private final IssueClient issueClient;

  public UserServiceImpl(UserRepository userRepository, IssueClient issueClient) {
    this.userRepository = userRepository;
    this.issueClient = issueClient;
  }

  @Override
  public UserResponseDTO createUser(UserCreateRequestDTO request) {
    if (userRepository.existsByEmail(request.email())) {
     
      throw new BadRequestException("Email already exists");
    }

    final UserRole role;
    try {
      role = UserRole.fromCode(request.role()); // 0/1 only
    } catch (IllegalArgumentException ex) {
      throw new BadRequestException(ex.getMessage());
    }

    User user = new User();
    user.setName(request.name());
    user.setEmail(request.email());
    user.setPassword(request.password()); 
    user.setProfile(request.profile());
    user.setRole(role);

    User saved = userRepository.save(user);
    return toDto(saved, "Your account is created successfully");
  }

  @Override
  @Transactional(readOnly = true)
  public UserResponseDTO login(LoginRequestDTO request) {
    User user = userRepository.findByEmail(request.email())
        .orElseThrow(() -> new BadRequestException("Invalid credentials"));

    if (!user.getPassword().equals(request.password())) {
      throw new BadRequestException("Invalid credentials");
    }

    return toDto(user, "Login successful");
  }

  @Override
  @Transactional(readOnly = true)
  public List<UserResponseDTO> getAllUsers() {
    return userRepository.findAll().stream().map(u -> toDto(u, null)).toList();
  }

  @Override
  @Transactional(readOnly = true)
  public UserResponseDTO getUserById(Long userId) {
    User user = userRepository.findById(userId)
        .orElseThrow(() -> new NotFoundException("User not found: " + userId));
    return toDto(user, "Successfully fetched");
  }

  @Override
  @Transactional(readOnly = true)
  public List<Issue> getIssuesByUserId(Long userId) {
    User user = userRepository.findById(userId)
        .orElseThrow(() -> new NotFoundException("User not found: " + userId));

    try {
      List<Issue> issues;

      
      if (user.getRole() != null && user.getRole().code() == ROLE_PROJECT_OWNER) {
        issues = issueClient.getIssuesByOwner(userId);
      } else {
        issues = issueClient.getIssuesByAssignee(userId);
      }

      return issues == null ? List.of() : issues;

    } catch (FeignException ex) {
      throw new ServiceUnavailableException("Issue service unavailable");
    }
  }

  @Override
  @Transactional(readOnly = true)
  public List<Issue> getIssuesByUsername(String username) {
    if (username == null || username.isBlank()) {
      throw new BadRequestException("username is required");
    }

    User user = userRepository.findFirstByNameIgnoreCase(username)
        .orElseThrow(() -> new NotFoundException("User not found: " + username));

    return getIssuesByUserId(user.getUserId());
  }

  private UserResponseDTO toDto(User u, String message) {
    return new UserResponseDTO(
        u.getUserId(),
        u.getName(),
        u.getEmail(),
        u.getProfile(),
        u.getRole() == null ? null : u.getRole().code(),
        message
    );
  }
}