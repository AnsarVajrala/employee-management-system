package com.example.demo.mapping;

import org.springframework.stereotype.Component;

import com.example.demo.dto.ProjectDTO;
import com.example.demo.entity.Project;

@Component
public class ProjectMapper {
	
	public ProjectDTO toDTO(Project project) {
		if(project == null) {
			return null;
		}
		
		ProjectDTO dto =new ProjectDTO();
		
		dto.setId(project.getId());
		dto.setProjectName(project.getProjectName());
		dto.setClientName(project.getClientName());
		dto.setStartDate(project.getStartDate());
		dto.setEndDate(project.getEndDate());
		dto.setStatus(project.getStatus());
		
		return dto;
	}
	
	public Project toEntity(ProjectDTO dto) {
		if(dto == null) {
			return null;
		}
		
		Project project = new Project();
		
		project.setId(dto.getId());
		project.setProjectName(dto.getProjectName());
		project.setClientName(dto.getClientName());
		project.setStartDate(dto.getStartDate());
		project.setEndDate(dto.getEndDate());
		project.setStatus(dto.getStatus());
		
		return project;
	}

}
