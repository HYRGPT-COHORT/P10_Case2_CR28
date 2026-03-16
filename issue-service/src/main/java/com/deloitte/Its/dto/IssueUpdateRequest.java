package com.deloitte.Its.dto;

import com.deloitte.Its.entity.IssuePriority;
import com.deloitte.Its.entity.IssueStatus;
import com.deloitte.Its.entity.IssueType;
import jakarta.validation.constraints.Size;

public class IssueUpdateRequest {

  @Size(max = 255)
  private String summary;

  @Size(max = 255)
  private String description;

  private IssuePriority priority;
  private IssueStatus status;
  private Long assigneeId;
  private String sprint;
  private Integer storyPoint;

  @Size(max = 255)
  private String tags;

  private IssueType type;

  public String getSummary() { return summary; }
  public void setSummary(String summary) { this.summary = summary; }

  public String getDescription() { return description; }
  public void setDescription(String description) { this.description = description; }

  public IssuePriority getPriority() { return priority; }
  public void setPriority(IssuePriority priority) { this.priority = priority; }

  public IssueStatus getStatus() { return status; }
  public void setStatus(IssueStatus status) { this.status = status; }

  public Long getAssigneeId() { return assigneeId; }
  public void setAssigneeId(Long assigneeId) { this.assigneeId = assigneeId; }

  public String getSprint() { return sprint; }
  public void setSprint(String sprint) { this.sprint = sprint; }

  public Integer getStoryPoint() { return storyPoint; }
  public void setStoryPoint(Integer storyPoint) { this.storyPoint = storyPoint; }

  public String getTags() { return tags; }
  public void setTags(String tags) { this.tags = tags; }

  public IssueType getType() { return type; }
  public void setType(IssueType type) { this.type = type; }
}