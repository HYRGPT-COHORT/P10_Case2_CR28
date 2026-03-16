package com.deloitte.Its.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "project-service")
public interface ProjectClient {

  @GetMapping("/api/projects/{projectId}")
  ResponseEntity<Void> getProject(@PathVariable("projectId") Long projectId);
}