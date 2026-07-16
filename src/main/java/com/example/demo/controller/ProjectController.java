package com.example.demo.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.dto.ProjectDTO;
import com.example.demo.service.ProjectService;

import io.swagger.v3.oas.annotations.Operation;

@RequestMapping("/api/project")
@RestController
public class ProjectController {
	private final ProjectService service;
	
	public ProjectController(ProjectService service) {
		this.service=service;
	}
	
	@GetMapping("/page")
	public Page<ProjectDTO> getProjects(@RequestParam(defaultValue ="0") int page,
			@RequestParam(defaultValue ="5") int size,
			@RequestParam(defaultValue ="id") String sortBy,
			@RequestParam(defaultValue ="asc") String direction){
		return service.getProjects(page, size, sortBy, direction);
	}
	
	@Operation(summary = "Get All Projects")
	@GetMapping
	public List<ProjectDTO> getAllProjects(){
		return service.getAllProjects();
	}
	
	@Operation(summary = "Get Project BY ID")
	@GetMapping("/{id}")
	public ProjectDTO getProjectById(@PathVariable Long id) {
		return service.getProjectById(id);
	}
	
	@Operation(summary = "Create the Project")
	@PostMapping
	public ProjectDTO saveProject(@RequestBody ProjectDTO project) {
		return service.saveProject(project);
	}
	
	@Operation(summary = "Update the Project")
	@PutMapping("/{id}")
	public ProjectDTO updateProject(@PathVariable Long id, @RequestBody ProjectDTO project) {
		return service.updateProject(id, project);
	}
	
	@Operation(summary = "Delete the Project BY ID")
	@DeleteMapping("/{id}")
	public String deleteProject(@PathVariable Long id) {
		service.deleteProject(id);
		return "Project details deleted successfully";
	}
}
