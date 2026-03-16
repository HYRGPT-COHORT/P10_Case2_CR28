package com.deloitte.Its.dto;
 
import java.time.LocalDate;
 
import jakarta.validation.constraints.AssertTrue;
 
public class ProjectResponseDTO {
 
    private Long id;
    private String projectName;
    private Long projectOwner;
    private LocalDate startDate;
    private LocalDate endDate;
 
    public ProjectResponseDTO() {}
 
    public ProjectResponseDTO(Long id, String projectName, Long projectOwner, LocalDate startDate, LocalDate endDate) {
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
 
    @AssertTrue(message = "End date must be after start date")
    public boolean isEndDateValid() {
        if (startDate == null || endDate == null) {
            return true;
        }
        return endDate.isAfter(startDate);
    }
}