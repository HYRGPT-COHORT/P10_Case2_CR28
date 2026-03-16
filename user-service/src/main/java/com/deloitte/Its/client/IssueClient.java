package com.deloitte.Its.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.deloitte.Its.common.Issue;

@FeignClient(name = "issue-service") // Eureka serviceId
public interface IssueClient {

  @GetMapping("/api/issues/owner/{ownerId}")
  List<Issue> getIssuesByOwner(@PathVariable("ownerId") Long ownerId);

  @GetMapping("/api/issues/assignee/{assigneeId}")
  List<Issue> getIssuesByAssignee(@PathVariable("assigneeId") Long assigneeId);
}

