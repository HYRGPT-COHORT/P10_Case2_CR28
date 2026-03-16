package com.deloitte.Its.dto;
 
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
 
import java.time.LocalDate;
 
public class ProjectRequestDTO {
 
    @NotBlank(message = "Project name is required")
    private String projectName;
 
    @NotNull(message = "Project owner is required")
    private Long projectOwner;
 
    @NotNull(message = "Start date is required")
    private LocalDate startDate;
 
    @NotNull(message = "End date is required")
    private LocalDate endDate;
 
    public ProjectRequestDTO() {}
 
    public String getProjectName() { return projectName; }
    public Long getProjectOwner() { return projectOwner; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
 
    public void setProjectName(String projectName) { this.projectName = projectName; }
    public void setProjectOwner(Long projectOwner) { this.projectOwner = projectOwner; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
 
    @JsonIgnore
    @AssertTrue(message = "End date must be after start date")
    public boolean isEndDateAfterStartDate() {
        if (startDate == null || endDate == null) {
            return true;
        }
        return endDate.isAfter(startDate);
    }
}