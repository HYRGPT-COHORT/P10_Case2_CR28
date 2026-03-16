package com.deloitte.Its.client;

import com.deloitte.Its.dto.RemoteUserDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "user-service")
public interface UserClient {

  @GetMapping("/api/users/{userId}")
  ResponseEntity<RemoteUserDTO> getUser(@PathVariable("userId") Long userId);
}