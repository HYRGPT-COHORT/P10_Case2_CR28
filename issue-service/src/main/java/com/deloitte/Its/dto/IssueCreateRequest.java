package com.deloitte.Its.dto;

import com.deloitte.Its.entity.IssuePriority;
import com.deloitte.Its.entity.IssueStatus;
import com.deloitte.Its.entity.IssueType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class IssueCreateRequest {

  @NotBlank
  @Size(max = 255)
  private String summary;

  @NotNull
  private Long projectId;

  @Size(max = 255)
  private String description;

  @NotNull
  private IssuePriority priority;

  private Long assigneeId;

  // allow input (optional) but default OPEN if null
  private IssueStatus status;

  private LocalDate createdOn;
  private LocalDate lastUpdated;

  @NotNull
  private Long ownerId; // maps to created_by

  @Size(max = 255)
  private String sprint;

  private Integer storyPoint;

  @Size(max = 255)
  private String tags;

  @NotNull
  private IssueType type;

  public String getSummary() { return summary; }
  public void setSummary(String summary) { this.summary = summary; }

  public Long getProjectId() { return projectId; }
  public void setProjectId(Long projectId) { this.projectId = projectId; }

  public String getDescription() { return description; }
  public void setDescription(String description) { this.description = description; }

  public IssuePriority getPriority() { return priority; }
  public void setPriority(IssuePriority priority) { this.priority = priority; }

  public Long getAssigneeId() { return assigneeId; }
  public void setAssigneeId(Long assigneeId) { this.assigneeId = assigneeId; }

  public IssueStatus getStatus() { return status; }
  public void setStatus(IssueStatus status) { this.status = status; }

  public LocalDate getCreatedOn() { return createdOn; }
  public void setCreatedOn(LocalDate createdOn) { this.createdOn = createdOn; }

  public LocalDate getLastUpdated() { return lastUpdated; }
  public void setLastUpdated(LocalDate lastUpdated) { this.lastUpdated = lastUpdated; }

  public Long getOwnerId() { return ownerId; }
  public void setOwnerId(Long ownerId) { this.ownerId = ownerId; }

  public String getSprint() { return sprint; }
  public void setSprint(String sprint) { this.sprint = sprint; }

  public Integer getStoryPoint() { return storyPoint; }
  public void setStoryPoint(Integer storyPoint) { this.storyPoint = storyPoint; }

  public String getTags() { return tags; }
  public void setTags(String tags) { this.tags = tags; }

  public IssueType getType() { return type; }
  public void setType(IssueType type) { this.type = type; }
}