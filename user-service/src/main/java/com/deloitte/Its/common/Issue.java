package com.deloitte.Its.common;

import java.time.LocalDate;

public class Issue {

  private Long id;
  private Long projectId;
  private Long ownerId;
  private Long assigneeId;
  private LocalDate createdOn;
  private LocalDate lastUpdated;
  private String summary;
  private String description;
  private IssuePriority priority;
  private IssueStatus status;
  private IssueType type;
  private String sprint;
  private Integer storyPoint;
  private String tags;

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public Long getProjectId() { return projectId; }
  public void setProjectId(Long projectId) { this.projectId = projectId; }

  public Long getOwnerId() { return ownerId; }
  public void setOwnerId(Long ownerId) { this.ownerId = ownerId; }

  public Long getAssigneeId() { return assigneeId; }
  public void setAssigneeId(Long assigneeId) { this.assigneeId = assigneeId; }

  public LocalDate getCreatedOn() { return createdOn; }
  public void setCreatedOn(LocalDate createdOn) { this.createdOn = createdOn; }

  public LocalDate getLastUpdated() { return lastUpdated; }
  public void setLastUpdated(LocalDate lastUpdated) { this.lastUpdated = lastUpdated; }

  public String getSummary() { return summary; }
  public void setSummary(String summary) { this.summary = summary; }

  public String getDescription() { return description; }
  public void setDescription(String description) { this.description = description; }

  public IssuePriority getPriority() { return priority; }
  public void setPriority(IssuePriority priority) { this.priority = priority; }

  public IssueStatus getStatus() { return status; }
  public void setStatus(IssueStatus status) { this.status = status; }

  public IssueType getType() { return type; }
  public void setType(IssueType type) { this.type = type; }

  public String getSprint() { return sprint; }
  public void setSprint(String sprint) { this.sprint = sprint; }

  public Integer getStoryPoint() { return storyPoint; }
  public void setStoryPoint(Integer storyPoint) { this.storyPoint = storyPoint; }

  public String getTags() { return tags; }
  public void setTags(String tags) { this.tags = tags; }
}
