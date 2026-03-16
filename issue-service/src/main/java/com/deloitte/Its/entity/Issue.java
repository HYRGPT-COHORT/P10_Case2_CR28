package com.deloitte.Its.entity;
 
import jakarta.persistence.*;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
 
import java.time.LocalDateTime;
 
@Entity
@Table(name = "issue")
public class Issue {
 
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
 
  @NotNull
  @Column(name = "project", nullable = false)
  private Long projectId;
 
  @NotNull
  @Column(name = "created_by", nullable = false)
  private Long ownerId;
 
  @Column(name = "assignee")
  private Long assigneeId;
 
  @NotNull
  @Column(name = "created_on", nullable = false, updatable = false)
  private LocalDateTime createdOn;
 
  @NotNull
  @Column(name = "last_updated", nullable = false)
  private LocalDateTime lastUpdated;
 
  @NotBlank
  @Column(name = "summary", nullable = false, length = 255)
  private String summary;
 
  @Column(name = "description", length = 255)
  private String description;
 
  @NotNull
  @Enumerated(EnumType.STRING)
  @Column(name = "priority", nullable = false, length = 30)
  private IssuePriority priority;
 
  @NotNull
  @Enumerated(EnumType.STRING)
  @Column(name = "status", nullable = false, length = 30)
  private IssueStatus status;
 
  @NotNull
  @Enumerated(EnumType.STRING)
  @Column(name = "type", nullable = false, length = 30)
  private IssueType type;
 
  @Column(name = "sprint", length = 255)
  private String sprint;
 
  @Column(name = "story_point")
  private Integer storyPoint;
 
  @Column(name = "tags", length = 255)
  private String tags;
 
  @PrePersist
  void onCreate() {
    LocalDateTime now = LocalDateTime.now();
    if (createdOn == null) createdOn = now;
    if (lastUpdated == null) lastUpdated = now; // equal on insert is OK
    if (status == null) status = IssueStatus.OPEN;
  }
 
  @PreUpdate
  void onUpdate() {
    lastUpdated = LocalDateTime.now();
  }
 
  // Validation: once persisted, lastUpdated must be strictly after createdOn
  @AssertTrue(message = "lastUpdated must be after createdOn")
  public boolean isLastUpdatedAfterCreatedOn() {
    if (createdOn == null || lastUpdated == null) return true;
    if (id == null) return true; 
    return lastUpdated.isAfter(createdOn);
  }
 
  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
 
  public Long getProjectId() { return projectId; }
  public void setProjectId(Long projectId) { this.projectId = projectId; }
 
  public Long getOwnerId() { return ownerId; }
  public void setOwnerId(Long ownerId) { this.ownerId = ownerId; }
 
  public Long getAssigneeId() { return assigneeId; }
  public void setAssigneeId(Long assigneeId) { this.assigneeId = assigneeId; }
 
  public LocalDateTime getCreatedOn() { return createdOn; }
  public void setCreatedOn(LocalDateTime createdOn) { this.createdOn = createdOn; }
 
  public LocalDateTime getLastUpdated() { return lastUpdated; }
  public void setLastUpdated(LocalDateTime lastUpdated) { this.lastUpdated = lastUpdated; }
 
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