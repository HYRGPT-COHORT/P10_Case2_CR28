package com.deloitte.Its.service.impl;
 
import com.deloitte.Its.client.IssueClient;
import com.deloitte.Its.dto.ProjectRequestDTO;
import com.deloitte.Its.dto.ProjectResponseDTO;
import com.deloitte.Its.dto.RemoteIssueDTO;
import com.deloitte.Its.dto.RemoteUserDTO;
import com.deloitte.Its.entity.Project;
import com.deloitte.Its.exception.BadRequestException;
import com.deloitte.Its.exception.NotFoundException;
import com.deloitte.Its.exception.ServiceUnavailableException;
import com.deloitte.Its.repo.ProjectRepository;
import com.deloitte.Its.service.ProjectService;
import feign.FeignException;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
 
import java.util.List;
 
@Service
public class ProjectServiceImpl implements ProjectService {
 
  private static final int ROLE_PROJECT_OWNER = 0;
  private static final String USER_SERVICE_URL = "http://user-service/api/users/{userId}";
 
  private final ProjectRepository projectRepository;
  private final RestTemplate restTemplate;
  private final IssueClient issueClient;
 
  public ProjectServiceImpl(ProjectRepository projectRepository, RestTemplate restTemplate, IssueClient issueClient) {
    this.projectRepository = projectRepository;
    this.restTemplate = restTemplate;
    this.issueClient = issueClient;
  }
 
  @Override
  @Transactional
  public ProjectResponseDTO create(ProjectRequestDTO request) {
    if (request.getProjectName() == null || request.getProjectName().isBlank()) {
      throw new BadRequestException("projectName is required");
    }
    if (request.getProjectOwner() == null) {
      throw new BadRequestException("projectOwner is required");
    }
 
    requireProjectOwnerRole(request.getProjectOwner());
 
    Project p = new Project();
    p.setProjectName(request.getProjectName());
    p.setProjectOwner(request.getProjectOwner());
    p.setStartDate(request.getStartDate());
    p.setEndDate(request.getEndDate());
 
    return toDto(projectRepository.save(p));
  }
 
  @Override
  @Transactional(readOnly = true)
  public ProjectResponseDTO getById(Long id) {
    Project p = projectRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("Project not found: " + id));
    return toDto(p);
  }
 
  @Override
  @Transactional(readOnly = true)
  public List<ProjectResponseDTO> getAll() {
    return projectRepository.findAll().stream().map(this::toDto).toList();
  }
 
  @Override
  @Transactional
  public ProjectResponseDTO update(Long id, ProjectRequestDTO request) {
    Project p = projectRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("Project not found: " + id));
 
    if (request.getProjectName() != null && !request.getProjectName().isBlank()) {
      p.setProjectName(request.getProjectName());
    }
    if (request.getProjectOwner() != null) {
      requireProjectOwnerRole(request.getProjectOwner());
      p.setProjectOwner(request.getProjectOwner());
    }
 
    p.setStartDate(request.getStartDate());
    p.setEndDate(request.getEndDate());
 
    return toDto(projectRepository.save(p));
  }
 
  @Override
  @Transactional
  public void delete(Long id) {
    if (!projectRepository.existsById(id)) {
      throw new NotFoundException("Project not found: " + id);
    }
 
    //delete issues first (cascade across services)
    try {
      issueClient.deleteIssuesByProjectId(id);
    } catch (FeignException ex) {
      throw new ServiceUnavailableException("Issue service unavailable (cannot cascade delete)");
    }
 
    projectRepository.deleteById(id);
  }
 
  @Override
  @Transactional(readOnly = true)
  public List<ProjectResponseDTO> getByOwnerId(Long ownerId) {
    requireProjectOwnerRole(ownerId);
    return projectRepository.findByProjectOwner(ownerId).stream().map(this::toDto).toList();
  }
 
  @Override
  @Transactional(readOnly = true)
  public List<RemoteIssueDTO> getIssuesByProjectId(Long projectId) {
 
      if (!projectRepository.existsById(projectId)) {
          throw new NotFoundException("Project not found: " + projectId);
      }
 
      try {
          List<RemoteIssueDTO> issues = issueClient.getIssuesByProjectId(projectId);
 
          if (issues == null || issues.isEmpty()) {
              throw new NotFoundException("No issues found in this project with id: " + projectId);
          }
 
          return issues;
 
      } catch (FeignException ex) {
          throw new ServiceUnavailableException("Issue service unavailable");
      }
  }
 
  @Override
  @Transactional(readOnly = true)
  public List<RemoteIssueDTO> getIssuesByProjectName(String projectName) {
 
      if (projectName == null || projectName.isBlank()) {
          throw new BadRequestException("projectName is required");
      }
 
      List<Project> list = projectRepository.findByProjectNameIgnoreCase(projectName);
 
      if (list.isEmpty()) {
          throw new NotFoundException("Project not found with name: " + projectName);
      }
 
      Long projectId = list.get(0).getId();
 
      List<RemoteIssueDTO> issues = issueClient.getIssuesByProjectId(projectId);
 
      if (issues == null || issues.isEmpty()) {
          throw new NotFoundException("No issues found in project with name: " + projectName);
      }
 
      return issues;
  }
 
  private void requireProjectOwnerRole(Long userId) {
    try {
      RemoteUserDTO user = restTemplate.getForObject(USER_SERVICE_URL, RemoteUserDTO.class, userId);
 
      if (user == null || user.getRole() == null) {
        throw new BadRequestException("Invalid userId: " + userId);
      }
      if (user.getRole() != ROLE_PROJECT_OWNER) {
        throw new BadRequestException("User is not PROJECT_OWNER (role 0)");
      }
 
    } catch (HttpClientErrorException ex) {
      HttpStatusCode status = ex.getStatusCode();
      if (status != null && status.value() == 404) {
        throw new BadRequestException("Invalid userId: " + userId);
      }
      throw new ServiceUnavailableException("User service unavailable");
    } catch (RestClientException ex) {
      throw new ServiceUnavailableException("User service unavailable");
    }
  }
 
  private ProjectResponseDTO toDto(Project p) {
    return new ProjectResponseDTO(
        p.getId(),
        p.getProjectName(),
        p.getProjectOwner(),
        p.getStartDate(),
        p.getEndDate()
    );
  }
}
 