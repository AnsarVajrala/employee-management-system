package com.example.demo.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.DepartmentDTO;
import com.example.demo.service.DepartmentService;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/api/department")
public class DepartmentController {
	private final DepartmentService service;
	
	public DepartmentController(DepartmentService service) {
		this.service=service;
	}
	
	@GetMapping("/page")
	public Page<DepartmentDTO> getDepartments(@RequestParam(defaultValue ="0") int page,
			@RequestParam(defaultValue ="5") int size,
			@RequestParam(defaultValue ="id") String sortBy,
			@RequestParam(defaultValue ="asc") String direction){
		return service.getDepartments(page, size, sortBy, direction);
	}
	
	@Operation(summary = "Get All Departments")
	@GetMapping
	public List<DepartmentDTO> getAllDepartments(){
		return service.getAllDepartments();
	}
	
	@Operation(summary = "Get Department BY ID")
	@GetMapping("/{id}")
	public DepartmentDTO getDepartmentById(@PathVariable Long id) {
		return service.getDepartmentById(id);
	}
	
	@Operation(summary = "Create the Department")
	@PostMapping
	public DepartmentDTO saveDepartment(@RequestBody DepartmentDTO department) {
		return service.saveDepartment(department);
	}
	
	@Operation(summary = "Update the Department")
	@PutMapping("/{id}")
	public DepartmentDTO updateDepartment(@PathVariable Long id, @RequestBody DepartmentDTO department) {
		return service.updateDepartment(id, department);
	}
	
	@Operation(summary = "Delete the Department BY ID")
	@DeleteMapping("/{id}")
	public String deleteDepartment(@PathVariable Long id) {
		service.deleteDepartment(id);
		return "Department details deleted successfully";
	}

}
