package com.deloitte.Its.controller;

import com.deloitte.Its.dto.IssueCreateRequest;
import com.deloitte.Its.dto.IssueResponse;
import com.deloitte.Its.dto.IssueUpdateRequest;
import com.deloitte.Its.service.IssueService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/issues")
public class IssueController {

  private final IssueService service;

  public IssueController(IssueService service) {
    this.service = service;
  }

  @PostMapping
  public ResponseEntity<IssueResponse> create(@Valid @RequestBody IssueCreateRequest req) {
    IssueResponse created = service.create(req);
    return ResponseEntity.status(HttpStatus.CREATED).body(created);
  }

  @GetMapping
  public ResponseEntity<List<IssueResponse>> getAll() {
    return ResponseEntity.ok(service.getAll());
  }

  @GetMapping("/{id}")
  
  public ResponseEntity<IssueResponse> getById(@PathVariable Long id) {
    return ResponseEntity.ok(service.getById(id));
  }

  @PutMapping("/{id}")
  public ResponseEntity<IssueResponse> update(@PathVariable Long id, @Valid @RequestBody IssueUpdateRequest req) {
    return ResponseEntity.ok(service.update(id, req));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }

  @GetMapping("/project/{projectId}")
  public ResponseEntity<List<IssueResponse>> byProject(@PathVariable Long projectId) {
    return ResponseEntity.ok(service.getByProjectId(projectId));
  }

  // NEW: called by project-service during project delete
  @DeleteMapping("/project/{projectId}")
  public ResponseEntity<Void> deleteByProject(@PathVariable Long projectId) {
    service.deleteByProjectId(projectId);
    return ResponseEntity.noContent().build();
  }

  @GetMapping("/owner/{ownerId}")
  public ResponseEntity<List<IssueResponse>> byOwner(@PathVariable Long ownerId) {
    return ResponseEntity.ok(service.getByOwnerId(ownerId));
  }

  @GetMapping("/assignee/{assigneeId}")
  public ResponseEntity<List<IssueResponse>> byAssignee(@PathVariable Long assigneeId) {
    return ResponseEntity.ok(service.getByAssigneeId(assigneeId));
  }
}
