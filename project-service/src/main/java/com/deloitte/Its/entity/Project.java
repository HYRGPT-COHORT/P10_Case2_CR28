package com.deloitte.Its.entity;
 
import jakarta.persistence.*;
import java.time.LocalDate;
 
@Entity
@Table(name = "project")
public class Project {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
 
    @Column(name = "project_name", nullable = false, length = 255)
    private String projectName;
 
    // stores the User's user_id from user-service
    @Column(name = "project_owner", nullable = false)
    private Long projectOwner;
 
    @Column(name = "start_date")
    private LocalDate startDate;
 
    @Column(name = "end_date")
    private LocalDate endDate;
 
    public Project() {}
 
    public Project(Long id, String projectName, Long projectOwner, LocalDate startDate, LocalDate endDate) {
        this.id = id;
        this.projectName = projectName;
        this.projectOwner = projectOwner;
        this.startDate = startDate;
        this.endDate = endDate;
    }
 
    public Long getId() { return id; }
    public String getProjectName() { return projectName; }
    public Long getProjectOwner() { return projectOwner; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
 
    public void setId(Long id) { this.id = id; }
    public void setProjectName(String projectName) { this.projectName = projectName; }
    public void setProjectOwner(Long projectOwner) { this.projectOwner = projectOwner; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
}