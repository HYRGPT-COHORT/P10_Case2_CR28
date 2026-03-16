package com.deloitte.Its.repo;

import com.deloitte.Its.entity.Project;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {
	
	List<Project> findByProjectOwner(Long projectOwner);
	  List<Project> findByProjectNameIgnoreCase(String projectName);
}