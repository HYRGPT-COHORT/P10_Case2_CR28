package com.deloitte.Its.service;

import com.deloitte.Its.dto.IssueCreateRequest;
import com.deloitte.Its.dto.IssueResponse;
import com.deloitte.Its.dto.IssueUpdateRequest;

import java.util.List;

public interface IssueService {
  IssueResponse create(IssueCreateRequest req);
  IssueResponse getById(Long id);
  List<IssueResponse> getAll();
  IssueResponse update(Long id, IssueUpdateRequest req);
  void delete(Long id);

  List<IssueResponse> getByProjectId(Long projectId);
  List<IssueResponse> getByOwnerId(Long ownerId);
  List<IssueResponse> getByAssigneeId(Long assigneeId);

  long deleteByProjectId(Long projectId); 
}
