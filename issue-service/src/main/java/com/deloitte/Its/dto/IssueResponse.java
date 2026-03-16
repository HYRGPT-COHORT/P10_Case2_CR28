package com.deloitte.Its.dto;
 
import com.deloitte.Its.entity.IssuePriority;

import com.deloitte.Its.entity.IssueStatus;

import com.deloitte.Its.entity.IssueType;
 
import java.time.LocalDateTime;
 
public class IssueResponse {
 
  private Long id;

  private String summary;

  private Long projectId;

  private String description;

  private IssuePriority priority;

  private Long assigneeId;

  private IssueStatus status;

  private LocalDateTime createdOn;

  private LocalDateTime lastUpdated;

  private Long ownerId;

  private String sprint;

  private Integer storyPoint;

  private String tags;

  private IssueType type;

 
 
  public Long getId() { return id; }

  public void setId(Long id) { this.id = id; }
 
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
 
  public LocalDateTime getCreatedOn() { return createdOn; }

  public void setCreatedOn(LocalDateTime createdOn) { this.createdOn = createdOn; }
 
  public LocalDateTime getLastUpdated() { return lastUpdated; }

  public void setLastUpdated(LocalDateTime lastUpdated) { this.lastUpdated = lastUpdated; }
 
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

 