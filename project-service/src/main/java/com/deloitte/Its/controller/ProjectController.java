package com.deloitte.Its.controller;
 
import com.deloitte.Its.dto.ProjectRequestDTO;
import com.deloitte.Its.dto.ProjectResponseDTO;
import com.deloitte.Its.dto.RemoteIssueDTO;
import com.deloitte.Its.service.ProjectService;
 
import jakarta.validation.Valid;
 
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
 
import java.util.List;
 
@RestController
@RequestMapping("/api/projects")
public class ProjectController {
 
  private final ProjectService projectService;
 
  public ProjectController(ProjectService projectService) {
    this.projectService = projectService;
  }
 
  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public ProjectResponseDTO create(@Valid @RequestBody ProjectRequestDTO request) {
    return projectService.create(request);
  }
 
  @GetMapping("/{id}")
  public ProjectResponseDTO getById(@PathVariable Long id) {
    return projectService.getById(id);
  }
 
  @GetMapping
  public List<ProjectResponseDTO> getAll() {
    return projectService.getAll();
  }
 
  @PutMapping("/{id}")
  public ProjectResponseDTO update(@PathVariable Long id, @Valid @RequestBody ProjectRequestDTO request) {
    return projectService.update(id, request);
  }
 
  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable Long id) {
    projectService.delete(id);
  }
//(inter-service)
  @GetMapping("/owner/{ownerId}")
  public List<ProjectResponseDTO> getProjectsByOwner(@PathVariable Long ownerId) {
    return projectService.getByOwnerId(ownerId);
  }
 
  // (inter-service)
  @GetMapping("/{projectId}/issues")
  public List<RemoteIssueDTO> getIssuesByProjectId(@PathVariable Long projectId) {
    return projectService.getIssuesByProjectId(projectId);
  }
 
  //  (inter-service)
  @GetMapping("/projectName/{projectName}/issues")
  public List<RemoteIssueDTO> getIssuesByProjectName(@PathVariable String projectName) {
    return projectService.getIssuesByProjectName(projectName);
  }
}