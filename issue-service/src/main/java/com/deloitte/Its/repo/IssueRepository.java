package com.deloitte.Its.repo;

import com.deloitte.Its.entity.Issue;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IssueRepository extends JpaRepository<Issue, Long> {
  List<Issue> findByProjectId(Long projectId);
  List<Issue> findByOwnerId(Long ownerId);
  List<Issue> findByAssigneeId(Long assigneeId);

  long deleteByProjectId(Long projectId);
}
