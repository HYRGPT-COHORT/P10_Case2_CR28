package com.deloitte.Its.service;

import java.util.List;

import com.deloitte.Its.common.Issue;
import com.deloitte.Its.dto.LoginRequestDTO;
import com.deloitte.Its.dto.UserCreateRequestDTO;
import com.deloitte.Its.dto.UserResponseDTO;

public interface UserService {

  UserResponseDTO createUser(UserCreateRequestDTO request);

  UserResponseDTO login(LoginRequestDTO request);

  List<UserResponseDTO> getAllUsers();

  UserResponseDTO getUserById(Long userId);

  // Inter-service endpoint (User -> Issue via RestTemplate)
  List<Issue> getIssuesByUserId(Long userId);
  List<Issue> getIssuesByUsername(String username);
}
