package com.deloitte.Its.service.impl;

import com.deloitte.Its.client.ProjectClient;
import com.deloitte.Its.client.UserClient;
import com.deloitte.Its.dto.IssueCreateRequest;
import com.deloitte.Its.dto.IssueResponse;
import com.deloitte.Its.dto.IssueUpdateRequest;
import com.deloitte.Its.dto.RemoteUserDTO;
import com.deloitte.Its.entity.Issue;
import com.deloitte.Its.entity.IssueStatus;
import com.deloitte.Its.exception.BadRequestException;
import com.deloitte.Its.exception.NotFoundException;
import com.deloitte.Its.exception.ServiceUnavailableException;
import com.deloitte.Its.repo.IssueRepository;
import com.deloitte.Its.service.IssueService;
import feign.FeignException;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class IssueServiceImpl implements IssueService {

  private static final int ROLE_PROJECT_OWNER = 0;
  private static final int ROLE_ASSIGNEE = 1;

  private final IssueRepository repo;
  private final UserClient userClient;
  private final ProjectClient projectClient;

  public IssueServiceImpl(IssueRepository repo, UserClient userClient, ProjectClient projectClient) {
    this.repo = repo;
    this.userClient = userClient;
    this.projectClient = projectClient;
  }

  @Override
  public IssueResponse create(IssueCreateRequest req) {
    requireProjectExists(req.getProjectId());
    requireUserWithRole(req.getOwnerId(), ROLE_PROJECT_OWNER, "ownerId must be PROJECT_OWNER (0)");
    if (req.getAssigneeId() != null) {
      requireUserWithRole(req.getAssigneeId(), ROLE_ASSIGNEE, "assigneeId must be ASSIGNEE (1)");
    }

    Issue i = new Issue();
    i.setSummary(req.getSummary());
    i.setProjectId(req.getProjectId());
    i.setDescription(req.getDescription());
    i.setPriority(req.getPriority());
    i.setAssigneeId(req.getAssigneeId());
    i.setStatus(req.getStatus() == null ? IssueStatus.OPEN : req.getStatus());
    i.setOwnerId(req.getOwnerId());
    i.setSprint(req.getSprint());
    i.setStoryPoint(req.getStoryPoint());
    i.setTags(req.getTags());
    i.setType(req.getType());

    return toResponse(repo.save(i));
  }

  @Override
  @Transactional(readOnly = true)
  public IssueResponse getById(Long id) {
    Issue i = repo.findById(id).orElseThrow(() -> new NotFoundException("Issue not found: " + id));
    return toResponse(i);
  }

  @Override
  @Transactional(readOnly = true)
  public List<IssueResponse> getAll() {
    return repo.findAll().stream().map(this::toResponse).toList();
  }

  @Override
  public IssueResponse update(Long id, IssueUpdateRequest req) {
    Issue i = repo.findById(id).orElseThrow(() -> new NotFoundException("Issue not found: " + id));

    if (req.getSummary() != null && !req.getSummary().isBlank()) i.setSummary(req.getSummary());
    if (req.getDescription() != null) i.setDescription(req.getDescription());
    if (req.getPriority() != null) i.setPriority(req.getPriority());
    if (req.getStatus() != null) i.setStatus(req.getStatus());
    if (req.getType() != null) i.setType(req.getType());
    if (req.getSprint() != null) i.setSprint(req.getSprint());
    if (req.getStoryPoint() != null) i.setStoryPoint(req.getStoryPoint());
    if (req.getTags() != null) i.setTags(req.getTags());

    if (req.getAssigneeId() != null) {
      requireUserWithRole(req.getAssigneeId(), ROLE_ASSIGNEE, "assigneeId must be ASSIGNEE (1)");
      i.setAssigneeId(req.getAssigneeId());
    }

    return toResponse(repo.save(i));
  }

  @Override
  public void delete(Long id) {
    if (!repo.existsById(id)) throw new NotFoundException("Issue not found: " + id);
    repo.deleteById(id);
  }

  @Override
  @Transactional(readOnly = true)
  public List<IssueResponse> getByProjectId(Long projectId) {
    return repo.findByProjectId(projectId).stream().map(this::toResponse).toList();
  }

  @Override
  @Transactional(readOnly = true)
  public List<IssueResponse> getByOwnerId(Long ownerId) {
    return repo.findByOwnerId(ownerId).stream().map(this::toResponse).toList();
  }

  @Override
  @Transactional(readOnly = true)
  public List<IssueResponse> getByAssigneeId(Long assigneeId) {
    return repo.findByAssigneeId(assigneeId).stream().map(this::toResponse).toList();
  }

  @Override
  public long deleteByProjectId(Long projectId) {
    return repo.deleteByProjectId(projectId);
  }

  private void requireUserWithRole(Long userId, int expectedRole, String roleErrorMessage) {
    try {
      ResponseEntity<RemoteUserDTO> resp = userClient.getUser(userId);
      RemoteUserDTO body = resp.getBody();
      if (body == null || body.getRole() == null) throw new BadRequestException("Invalid userId (no role): " + userId);
      if (body.getRole() != expectedRole) throw new BadRequestException(roleErrorMessage);
    } catch (FeignException.NotFound ex) {
      throw new BadRequestException("Invalid userId: " + userId);
    } catch (FeignException ex) {
      throw new ServiceUnavailableException("User service unavailable");
    }
  }

  private void requireProjectExists(Long projectId) {
    try {
      projectClient.getProject(projectId);
    } catch (FeignException.NotFound ex) {
      throw new BadRequestException("Invalid projectId: " + projectId);
    } catch (FeignException ex) {
      throw new ServiceUnavailableException("Project service unavailable");
    }
  }
  private IssueResponse toResponse(Issue i) {
	    IssueResponse r = new IssueResponse();
	    r.setId(i.getId());
	    r.setSummary(i.getSummary());
	    r.setProjectId(i.getProjectId());
	    r.setDescription(i.getDescription());
	    r.setPriority(i.getPriority());
	    r.setAssigneeId(i.getAssigneeId());
	    r.setStatus(i.getStatus());
	    r.setCreatedOn(i.getCreatedOn());
	    r.setLastUpdated(i.getLastUpdated());
	    r.setOwnerId(i.getOwnerId());
	    r.setSprint(i.getSprint());
	    r.setStoryPoint(i.getStoryPoint());
	    r.setTags(i.getTags());
	    r.setType(i.getType());
	    return r;
	  }
	}