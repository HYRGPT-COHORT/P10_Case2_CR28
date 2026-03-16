
package com.deloitte.Its.service;

import com.deloitte.Its.dto.ProjectRequestDTO;
import com.deloitte.Its.dto.ProjectResponseDTO;
import com.deloitte.Its.dto.RemoteIssueDTO;

import java.util.List;

public interface ProjectService {
    ProjectResponseDTO create(ProjectRequestDTO request);
    ProjectResponseDTO getById(Long id);
    List<ProjectResponseDTO> getAll();
    ProjectResponseDTO update(Long id, ProjectRequestDTO request);
    void delete(Long id);
    
    List<ProjectResponseDTO> getByOwnerId(Long ownerId);
    
    List<RemoteIssueDTO> getIssuesByProjectId(Long projectId);
 
    List<RemoteIssueDTO> getIssuesByProjectName(String projectName);
 
}