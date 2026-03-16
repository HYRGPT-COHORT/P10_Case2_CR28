package com.deloitte.Its.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.deloitte.Its.dto.RemoteUserDTO;

@FeignClient(name = "user-service")
public interface UserClient {

  @GetMapping("/api/users/{userId}")
  ResponseEntity<RemoteUserDTO> getUserById(@PathVariable("userId") Long userId);
}